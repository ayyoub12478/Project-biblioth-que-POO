package ma.bibliotheque.service;

import ma.bibliotheque.dao.LivreDAO;
import ma.bibliotheque.dao.MembreDAO;
import ma.bibliotheque.dao.impl.LivreDAOImpl;
import ma.bibliotheque.dao.impl.MembreDAOImpl;
import ma.bibliotheque.model.Livre;
import ma.bibliotheque.model.Membre;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class BibliothequeService {
    private final LivreDAO livreDAO = new LivreDAOImpl();
    private final MembreDAO membreDAO = new MembreDAOImpl();

    public void ajouterLivre(Livre livre) {
        livreDAO.save(livre);
    }

    public void modifierLivre(Livre livre) {
        livreDAO.update(livre);
    }

    public void supprimerLivre(String id) {
        livreDAO.delete(id);
    }

    public List<Livre> rechercherLivre(String mot) {
        List<Livre> result = new ArrayList<>();
        List<Livre> byTitre = livreDAO.findByTitre(mot);
        List<Livre> byAuteur = livreDAO.findByAuteur(mot);
        
        Set<String> addedIds = new java.util.HashSet<>();
        for (Livre livre : byTitre) {
            if (livre != null && livre.getId() != null && !addedIds.contains(livre.getId())) {
                result.add(livre);
                addedIds.add(livre.getId());
            }
        }
        for (Livre livre : byAuteur) {
            if (livre != null && livre.getId() != null && !addedIds.contains(livre.getId())) {
                result.add(livre);
                addedIds.add(livre.getId());
            }
        }
        
        return result;
    }

    public List<Livre> getLivresDisponibles() {
        return livreDAO.findDisponibles();
    }

    public List<Livre> getTousLesLivres() {
        return livreDAO.findAll();
    }

    public void ajouterMembre(Membre membre) throws Exception {
        if (membre.isValid()) {
            try {
                membreDAO.save(membre);
            } catch (java.sql.SQLException e) {
                throw new Exception("Erreur de base de données: " + e.getMessage());
            }
        } else {
            throw new Exception("Données du membre invalides. Veuillez remplir tous les champs correctement.");
        }
    }

    public void modifierMembre(Membre membre) {
        membreDAO.update(membre);
    }

    public void activerDesactiverMembre(int id) {
        Membre membre = membreDAO.findById(id);
        if (membre != null) {
            if (membre.isActif()) {
                membre.desactiver();
            } else {
                membre.activer();
            }
            membreDAO.update(membre);
        }
    }

    public List<Membre> rechercherMembres() {
        return membreDAO.findAll();
    }
}
