package ma.bibliotheque.dao;

import ma.bibliotheque.model.Membre;
import java.util.List;

public interface MembreDAO {
    void save(Membre membre);
    Membre findById(int id);
    Membre findByEmail(String email);
    List<Membre> findAll();
    List<Membre> findActifs();
    void update(Membre membre);
    void delete(int id);
}
