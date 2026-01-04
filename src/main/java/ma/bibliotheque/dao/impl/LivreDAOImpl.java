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
        if (id == null) {
            return null;
        }
        for (Livre l : livres) {
            if (l.getId() != null && l.getId().equals(id)) {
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
        if (livre == null || livre.getId() == null) {
            return;
        }
        for (int i = 0; i < livres.size(); i++) {
            if (livres.get(i).getId() != null && livres.get(i).getId().equals(livre.getId())) {
                livres.set(i, livre);
                return;
            }
        }
    }

    @Override
    public void delete(String id) {
        if (id == null) {
            return;
        }
        livres.removeIf(l -> l.getId() != null && l.getId().equals(id));
    }
    
    @Override
    public List<Livre> findByAuteur(String auteur) {
        List<Livre> result = new ArrayList<>();
        if (auteur == null || auteur.trim().isEmpty()) {
            return result;
        }
        String searchTerm = auteur.trim().toLowerCase();
        for (Livre l : livres) {
            if (l.getAuteur() != null && l.getAuteur().toLowerCase().contains(searchTerm)) {
                result.add(l);
            }
        }
        return result;
    }       
    @Override
    public List<Livre> findByTitre(String titre) {
        List<Livre> result = new ArrayList<>();
        if (titre == null || titre.trim().isEmpty()) {
            return result;
        }
        String searchTerm = titre.trim().toLowerCase();
        for (Livre l : livres) {
            if (l.getTitre() != null && l.getTitre().toLowerCase().contains(searchTerm)) {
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
