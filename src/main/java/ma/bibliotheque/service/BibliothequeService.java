package ma.bibliotheque.service;

import ma.bibliotheque.dao.LivreDAO;
import ma.bibliotheque.dao.impl.LivreDAOImpl;
import ma.bibliotheque.model.Livre;
import java.util.ArrayList;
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
}
