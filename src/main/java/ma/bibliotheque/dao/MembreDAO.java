package ma.bibliotheque.dao;

import java.util.List;
import ma.bibliotheque.model.Membre;

public interface MembreDAO {
    void save(Membre membre);
    void update(Membre membre);
    Membre findById(int id);
    List<Membre> findAll();
    void delete(int id);
}
