package ma.bibliotheque.dao;
import ma.bibliotheque.model.Emprunt;
import java.util.List;



public interface EmpruntDAO {
    void save(Emprunt emprunt);
    void update(Emprunt emprunt);
    Emprunt findById(int id);
    List<Emprunt> findAll();
    List<Emprunt> findEnCours();
    List<Emprunt> findByMembre(int idMembre);
    int countEmpruntsEnCours(int idMembre);
}
