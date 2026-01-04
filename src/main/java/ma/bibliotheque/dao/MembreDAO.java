package ma.bibliotheque.dao;

import java.sql.SQLException;
import java.util.List;
import ma.bibliotheque.model.Membre;

public interface MembreDAO {
    void save(Membre membre) throws SQLException;
    Membre findById(int id);
    Membre findByEmail(String email);
    List<Membre> findAll();
    List<Membre> findActifs();
    void update(Membre membre);
    void delete(int id);
}
