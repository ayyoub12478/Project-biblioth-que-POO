package ma.bibliotheque.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import ma.bibliotheque.dao.MembreDAO;
import ma.bibliotheque.model.Membre;
import ma.bibliotheque.util.DatabaseConnection;

public class MembreDAOImpl implements MembreDAO {

    private Connection connection;

    public MembreDAOImpl() {
    }
    
    private Connection getConnection() {
        if (connection == null) {
            connection = DatabaseConnection.getInstance().getConnection();
        }
        return connection;
    }

    @Override
    public void save(Membre membre) throws SQLException {
        Connection conn = getConnection();
        if (conn == null) throw new SQLException();
        
        if (membre.getId() == 0) {
            try (PreparedStatement stmt = conn.prepareStatement("SELECT MAX(id) FROM membres");
                 ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    membre.setId(rs.getInt(1) + 1);
                } else {
                    membre.setId(1);
                }
            }
        }
        
        try (PreparedStatement stmt = conn.prepareStatement("INSERT INTO membres (id, nom, prenom, email, actif) VALUES (?, ?, ?, ?, ?)")) {
            stmt.setInt(1, membre.getId());
            stmt.setString(2, membre.getNom());
            stmt.setString(3, membre.getPrenom());
            stmt.setString(4, membre.getEmail());
            stmt.setBoolean(5, membre.isActif());
            stmt.executeUpdate();
        }
    }

    @Override
    public Membre findById(int id) {
        Connection conn = getConnection();
        if (conn == null) return null;
        try (PreparedStatement stmt = conn.prepareStatement("SELECT * FROM membres WHERE id = ?")) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) return buildMembre(rs);
            }
        } catch (SQLException e) {
        }
        return null;
    }

    @Override
    public Membre findByEmail(String email) {
        Connection conn = getConnection();
        if (conn == null) return null;
        try (PreparedStatement stmt = conn.prepareStatement("SELECT * FROM membres WHERE LOWER(email) = LOWER(?)")) {
            stmt.setString(1, email);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) return buildMembre(rs);
            }
        } catch (SQLException e) {
        }
        return null;
    }

    @Override
    public List<Membre> findAll() {
        List<Membre> result = new ArrayList<>();
        Connection conn = getConnection();
        if (conn == null) return result;
        try (PreparedStatement stmt = conn.prepareStatement("SELECT * FROM membres");
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) result.add(buildMembre(rs));
        } catch (SQLException e) {
        }
        return result;
    }

    @Override
    public List<Membre> findActifs() {
        List<Membre> result = new ArrayList<>();
        Connection conn = getConnection();
        if (conn == null) return result;
        try (PreparedStatement stmt = conn.prepareStatement("SELECT * FROM membres WHERE actif = true");
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) result.add(buildMembre(rs));
        } catch (SQLException e) {
        }
        return result;
    }

    @Override
    public void update(Membre membre) {
        Connection conn = getConnection();
        if (conn == null) return;
        
        try (PreparedStatement stmt = conn.prepareStatement("UPDATE membres SET nom = ?, prenom = ?, email = ?, actif = ? WHERE id = ?")) {
            stmt.setString(1, membre.getNom());
            stmt.setString(2, membre.getPrenom());
            stmt.setString(3, membre.getEmail());
            stmt.setBoolean(4, membre.isActif());
            stmt.setInt(5, membre.getId());
            stmt.executeUpdate();
        } catch (SQLException e) {
        }
    }

    @Override
    public void delete(int id) {
        Connection conn = getConnection();
        if (conn == null) return;
        try (PreparedStatement stmt = conn.prepareStatement("DELETE FROM membres WHERE id = ?")) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
        }
    }

    private Membre buildMembre(ResultSet rs) throws SQLException {
        Membre m = new Membre(rs.getInt("id"), rs.getString("nom"), rs.getString("prenom"), rs.getString("email"));
        if (!rs.getBoolean("actif")) m.desactiver();
        return m;
    }

}
