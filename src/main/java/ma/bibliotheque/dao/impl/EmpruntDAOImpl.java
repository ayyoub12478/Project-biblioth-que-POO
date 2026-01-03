package ma.bibliotheque.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import ma.bibliotheque.dao.EmpruntDAO;
import ma.bibliotheque.dao.LivreDAO;
import ma.bibliotheque.dao.MembreDAO;
import ma.bibliotheque.model.Emprunt;
import ma.bibliotheque.model.Livre;
import ma.bibliotheque.model.Membre;
import ma.bibliotheque.util.DatabaseConnection;

public class EmpruntDAOImpl implements EmpruntDAO {

    private final Connection connection;
    private final LivreDAO livreDAO = new LivreDAOImpl();
    private final MembreDAO membreDAO = new MembreDAOImpl();

    public EmpruntDAOImpl() {
        this.connection = DatabaseConnection.getInstance().getConnection();
    }

    @Override
    public void save(Emprunt emprunt) {
        String sql = "INSERT INTO emprunts (date_emprunt, date_retour_prevue, date_retour_effective, livre_isbn, membre_id) "
                + "VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setDate(1, new java.sql.Date(emprunt.getDateEmprunt().getTime()));
            stmt.setDate(2, new java.sql.Date(emprunt.getDateRetourPrevue().getTime()));
            if (emprunt.getDateRetourEffective() != null) {
                stmt.setDate(3, new java.sql.Date(emprunt.getDateRetourEffective().getTime()));
            } else {
                stmt.setNull(3, java.sql.Types.DATE);
            }
            stmt.setString(4, emprunt.getLivre().getId());
            stmt.setInt(5, emprunt.getMembre().getId());
            stmt.executeUpdate();

            try (ResultSet keys = stmt.getGeneratedKeys()) {
                if (keys.next()) {
                    emprunt.setId(keys.getInt(1));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void update(Emprunt emprunt) {
        String sql = "UPDATE emprunts SET date_emprunt = ?, date_retour_prevue = ?, date_retour_effective = ?, "
                + "livre_isbn = ?, membre_id = ? WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setDate(1, new java.sql.Date(emprunt.getDateEmprunt().getTime()));
            stmt.setDate(2, new java.sql.Date(emprunt.getDateRetourPrevue().getTime()));
            if (emprunt.getDateRetourEffective() != null) {
                stmt.setDate(3, new java.sql.Date(emprunt.getDateRetourEffective().getTime()));
            } else {
                stmt.setNull(3, java.sql.Types.DATE);
            }
            stmt.setString(4, emprunt.getLivre().getId());
            stmt.setInt(5, emprunt.getMembre().getId());
            stmt.setInt(6, emprunt.getId());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public Emprunt findById(int id) {
        String sql = "SELECT * FROM emprunts WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<Emprunt> findAll() {
        String sql = "SELECT * FROM emprunts";
        List<Emprunt> result = new ArrayList<>();
        try (PreparedStatement stmt = connection.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                result.add(mapRow(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return result;
    }

    @Override
    public List<Emprunt> findEnCours() {
        String sql = "SELECT * FROM emprunts WHERE date_retour_effective IS NULL";
        List<Emprunt> result = new ArrayList<>();
        try (PreparedStatement stmt = connection.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                result.add(mapRow(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return result;
    }

    @Override
    public List<Emprunt> findByMembre(int idMembre) {
        String sql = "SELECT * FROM emprunts WHERE membre_id = ?";
        List<Emprunt> result = new ArrayList<>();
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, idMembre);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    result.add(mapRow(rs));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return result;
    }

    @Override
    public int countEmpruntsEnCours(int idMembre) {
        String sql = "SELECT COUNT(*) FROM emprunts WHERE membre_id = ? AND date_retour_effective IS NULL";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, idMembre);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    private Emprunt mapRow(ResultSet rs) throws SQLException {
        Emprunt emprunt = new Emprunt();
        emprunt.setId(rs.getInt("id"));
        emprunt.setDateEmprunt(toUtilDate(rs.getDate("date_emprunt")));
        emprunt.setDateRetourPrevue(toUtilDate(rs.getDate("date_retour_prevue")));
        emprunt.setDateRetourEffective(toUtilDate(rs.getDate("date_retour_effective")));

        String isbn = rs.getString("livre_isbn");
        Livre livre = livreDAO.findById(isbn);
        if (livre == null) {
            livre = new Livre(isbn, "N/A", "N/A", 0);
            if (emprunt.getDateRetourEffective() == null) {
                livre.setDisponible(false);
            }
        }
        emprunt.setLivre(livre);

        int membreId = rs.getInt("membre_id");
        Membre membre = membreDAO.findById(membreId);
        if (membre == null) {
            membre = new Membre(membreId, "N/A", "N/A", "N/A");
        }
        emprunt.setMembre(membre);

        return emprunt;
    }

    private Date toUtilDate(java.sql.Date date) {
        if (date == null) {
            return null;
        }
        return new Date(date.getTime());
    }
}
