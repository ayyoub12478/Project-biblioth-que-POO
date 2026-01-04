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

    private Connection connection;
    private final LivreDAO livreDAO = new LivreDAOImpl();
    private final MembreDAO membreDAO = new MembreDAOImpl();

    public EmpruntDAOImpl() {
    }
    
    private Connection getConnection() {
        if (connection == null) {
            connection = DatabaseConnection.getInstance().getConnection();
        }
        return connection;
    }

    @Override
    public void save(Emprunt emprunt) {
        Connection conn = getConnection();
        if (conn == null) return;
        
        String sql = "INSERT INTO emprunts (date_emprunt, date_retour_prevue, date_retour_effective, livre_isbn, membre_id) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setDate(1, emprunt.getDateEmprunt() != null ? new java.sql.Date(emprunt.getDateEmprunt().getTime()) : null);
            stmt.setDate(2, emprunt.getDateRetourPrevue() != null ? new java.sql.Date(emprunt.getDateRetourPrevue().getTime()) : null);
            stmt.setDate(3, emprunt.getDateRetourEffective() != null ? new java.sql.Date(emprunt.getDateRetourEffective().getTime()) : null);
            stmt.setString(4, emprunt.getLivre().getId());
            stmt.setInt(5, emprunt.getMembre().getId());
            stmt.executeUpdate();
            
            try (ResultSet keys = stmt.getGeneratedKeys()) {
                if (keys.next()) emprunt.setId(keys.getInt(1));
            }
        } catch (SQLException e) {
        }
    }

    @Override
    public void update(Emprunt emprunt) {
        Connection conn = getConnection();
        if (conn == null) return;
        
        String sql = "UPDATE emprunts SET date_emprunt = ?, date_retour_prevue = ?, date_retour_effective = ?, livre_isbn = ?, membre_id = ? WHERE id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setDate(1, emprunt.getDateEmprunt() != null ? new java.sql.Date(emprunt.getDateEmprunt().getTime()) : null);
            stmt.setDate(2, emprunt.getDateRetourPrevue() != null ? new java.sql.Date(emprunt.getDateRetourPrevue().getTime()) : null);
            stmt.setDate(3, emprunt.getDateRetourEffective() != null ? new java.sql.Date(emprunt.getDateRetourEffective().getTime()) : null);
            stmt.setString(4, emprunt.getLivre().getId());
            stmt.setInt(5, emprunt.getMembre().getId());
            stmt.setInt(6, emprunt.getId());
            stmt.executeUpdate();
        } catch (SQLException e) {
        }
    }

    @Override
    public Emprunt findById(int id) {
        Connection conn = getConnection();
        if (conn == null) return null;
        try (PreparedStatement stmt = conn.prepareStatement("SELECT * FROM emprunts WHERE id = ?")) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) return buildEmprunt(rs);
            }
        } catch (SQLException e) {
        }
        return null;
    }

    @Override
    public List<Emprunt> findAll() {
        List<Emprunt> result = new ArrayList<>();
        Connection conn = getConnection();
        if (conn == null) return result;
        try (PreparedStatement stmt = conn.prepareStatement("SELECT * FROM emprunts");
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) result.add(buildEmprunt(rs));
        } catch (SQLException e) {
        }
        return result;
    }

    @Override
    public List<Emprunt> findEnCours() {
        List<Emprunt> result = new ArrayList<>();
        Connection conn = getConnection();
        if (conn == null) return result;
        try (PreparedStatement stmt = conn.prepareStatement("SELECT * FROM emprunts WHERE date_retour_effective IS NULL");
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) result.add(buildEmprunt(rs));
        } catch (SQLException e) {
        }
        return result;
    }

    @Override
    public List<Emprunt> findByMembre(int idMembre) {
        List<Emprunt> result = new ArrayList<>();
        Connection conn = getConnection();
        if (conn == null) return result;
        try (PreparedStatement stmt = conn.prepareStatement("SELECT * FROM emprunts WHERE membre_id = ?")) {
            stmt.setInt(1, idMembre);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) result.add(buildEmprunt(rs));
            }
        } catch (SQLException e) {
        }
        return result;
    }

    @Override
    public int countEmpruntsEnCours(int idMembre) {
        Connection conn = getConnection();
        if (conn == null) return 0;
        try (PreparedStatement stmt = conn.prepareStatement("SELECT COUNT(*) FROM emprunts WHERE membre_id = ? AND date_retour_effective IS NULL")) {
            stmt.setInt(1, idMembre);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) return rs.getInt(1);
            }
        } catch (SQLException e) {
        }
        return 0;
    }

    private Emprunt buildEmprunt(ResultSet rs) throws SQLException {
        Emprunt e = new Emprunt();
        e.setId(rs.getInt("id"));
        java.sql.Date d1 = rs.getDate("date_emprunt");
        e.setDateEmprunt(d1 != null ? new Date(d1.getTime()) : null);
        java.sql.Date d2 = rs.getDate("date_retour_prevue");
        e.setDateRetourPrevue(d2 != null ? new Date(d2.getTime()) : null);
        java.sql.Date d3 = rs.getDate("date_retour_effective");
        e.setDateRetourEffective(d3 != null ? new Date(d3.getTime()) : null);
        String isbn = rs.getString("livre_isbn");
        Livre livre = livreDAO.findById(isbn);
        if (livre == null) livre = new Livre(isbn, "N/A", "N/A", 0);
        e.setLivre(livre);
        int membreId = rs.getInt("membre_id");
        Membre membre = membreDAO.findById(membreId);
        if (membre == null) membre = new Membre(membreId, "N/A", "N/A", "N/A");
        e.setMembre(membre);
        return e;
    }

}
