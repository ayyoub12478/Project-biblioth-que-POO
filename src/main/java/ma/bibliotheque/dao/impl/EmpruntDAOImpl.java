package ma.bibliotheque.dao.impl;

import java.util.List;
import ma.bibliotheque.dao.EmpruntDAO;
import ma.bibliotheque.model.Emprunt;

public class EmpruntDAOImpl implements EmpruntDAO {

    @Override
    public void save(Emprunt emprunt) {
        
    }

    @Override
    public void update(Emprunt emprunt) {
      
    }

    @Override
    public Emprunt findById(int id) {
        return null;
    }


    @Override
    public List<Emprunt> findByMembre(int idMembre) {
        return List.of();
    }

    @Override
    public List<Emprunt> findEnCours() {
        return List.of();
    }

    @Override
    public int countEmpruntsEnCours(int idMembre) {
        return 0;
    }
}
