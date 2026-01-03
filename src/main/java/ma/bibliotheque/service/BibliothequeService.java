package ma.bibliotheque.service;

import ma.bibliotheque.dao.LivreDAO;
import ma.bibliotheque.dao.MembreDAO;
import ma.bibliotheque.dao.impl.LivreDAOImpl;
import ma.bibliotheque.dao.impl.MembreDAOImpl;
import ma.bibliotheque.model.Livre;
import ma.bibliotheque.model.Membre;
import ma.bibliotheque.model.Emprunt;
import java.util.ArrayList;
import java.util.List;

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
        result.addAll(livreDAO.findByTitre(mot));
        result.addAll(livreDAO.findByAuteur(mot));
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
            membreDAO.save(membre);
        } else {
            throw new Exception("Données du membre invalides");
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

    public List<Emprunt> getHistoriqueEmprunts(Membre membre) {
        return new ArrayList<>();
    }
}
