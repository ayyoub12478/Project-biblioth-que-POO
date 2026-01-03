package ma.bibliotheque.dao.impl;

import ma.bibliotheque.dao.LivreDAO;
import ma.bibliotheque.model.Livre;

import java.util.ArrayList;
import java.util.List;

public class LivreDAOImpl implements LivreDAO {

    private static final List<Livre> livres = new ArrayList<>();

    @Override
    public void save(Livre livre) {
        livres.add(livre);
    }

    @Override
    public Livre findById(String id) {
        for (Livre l : livres) {
            if (l.getId().equals(id)) {
                return l;
            }
        }
        return null;
    }

    @Override
    public List<Livre> findAll() {
        return livres;
    }

    @Override
    public void update(Livre livre) {
        for (int i = 0; i < livres.size(); i++) {
            if (livres.get(i).getId().equals(livre.getId())) {
                livres.set(i, livre);
                return;
            }
        }
    }

    @Override
    public void delete(String id) {
        livres.removeIf(l -> l.getId().equals(id));
    }
    
    @Override
    public List<Livre> findByAuteur(String auteur) {
        List<Livre> result = new ArrayList<>();
        for (Livre l : livres) {
            if (l.getAuteur().equalsIgnoreCase(auteur)) {
                result.add(l);
            }
        }
        return result;
    }       
    @Override
    public List<Livre> findByTitre(String titre) {
        List<Livre> result = new ArrayList<>();
        for (Livre l : livres) {
            if (l.getTitre().equalsIgnoreCase(titre)) {
                result.add(l);
            }
        }
        return result;
    }
    @Override
    public List<Livre> findDisponibles() {
        List<Livre> result = new ArrayList<>();
        for (Livre l : livres) {
            if (l.isDisponible()) {
                result.add(l);
            }
        }
        return result;
    }
    
}
