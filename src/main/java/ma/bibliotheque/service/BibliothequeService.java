package ma.bibliotheque.service;

import ma.bibliotheque.dao.LivreDAO;
import ma.bibliotheque.dao.impl.LivreDAOImpl;
import ma.bibliotheque.model.Livre;
import java.util.List;

public class BibliothequeService {
    private final LivreDAO livreDAO = new LivreDAOImpl();

    public void ajouterLivre(Livre livre) {
        livreDAO.save(livre);
    }

    public void modifierLivre(Livre livre) {
        livreDAO.update(livre);
    }

    public void supprimerLivre(String id) {
        livreDAO.delete(id);
    }

    public List<Livre> rechercherParTitre(String titre) {
        return livreDAO.findByTitre(titre);
    }

    public List<Livre> rechercherParAuteur(String auteur) {
        return livreDAO.findByAuteur(auteur);
    }

    public List<Livre> getLivresDisponibles() {
        return livreDAO.findDisponibles();
    }

    public List<Livre> getTousLesLivres() {
        return livreDAO.findAll();
    }
}
