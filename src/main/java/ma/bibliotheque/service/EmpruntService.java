package ma.bibliotheque.service;

import java.util.Date;

import ma.bibliotheque.dao.EmpruntDAO;
import ma.bibliotheque.dao.LivreDAO;
import ma.bibliotheque.dao.impl.EmpruntDAOImpl;
import ma.bibliotheque.dao.impl.LivreDAOImpl;
import ma.bibliotheque.exception.LimiteEmpruntDepasseeException;
import ma.bibliotheque.exception.LivreIndisponibleException;
import ma.bibliotheque.exception.MembreInactifException;
import ma.bibliotheque.model.Emprunt;
import ma.bibliotheque.model.Livre;
import ma.bibliotheque.model.Membre;
import ma.bibliotheque.util.DateUtils;

public class EmpruntService {

    private EmpruntDAO empruntDAO;
    private LivreDAO livreDAO;

    public EmpruntService() {
        this.empruntDAO = new EmpruntDAOImpl();
        this.livreDAO = new LivreDAOImpl();
    }

    public void emprunterLivre(Livre livre, Membre membre)
            throws LivreIndisponibleException, MembreInactifException, LimiteEmpruntDepasseeException {

        if (membre == null || !membre.isActif())
            throw new MembreInactifException();

        if (empruntDAO.countEmpruntsEnCours(membre.getId()) >= 3)
            throw new LimiteEmpruntDepasseeException();

        if (livre == null || !livre.isDisponible())
            throw new LivreIndisponibleException();

        livre.emprunter();
        livreDAO.update(livre);
        
        Emprunt e = new Emprunt();
        e.setLivre(livre);
        e.setMembre(membre);
        e.setDateEmprunt(new Date());
        e.setDateRetourPrevue(DateUtils.plusDays(14));

        empruntDAO.save(e);
    }

    public double retournerLivre(Emprunt emprunt) {
        emprunt.setDateRetourEffective(new Date());
        if (emprunt.getLivre() != null) {
            emprunt.getLivre().retourner();
            livreDAO.update(emprunt.getLivre());
        }
        double penalite = calculerPenalite(emprunt);
        empruntDAO.update(emprunt);
        return penalite;
    }

    public java.util.List<Emprunt> getEmpruntsEnRetard() {
        java.util.List<Emprunt> result = new java.util.ArrayList<>();
        Date now = new Date();
        for (Emprunt e : empruntDAO.findEnCours()) {
            if (e.getDateRetourPrevue() != null && DateUtils.daysBetween(e.getDateRetourPrevue(), now) > 0) {
                result.add(e);
            }
        }
        return result;
    }

    private double calculerPenalite(Emprunt emprunt) {
        if (emprunt.getDateRetourEffective() == null) return 0;

        long retard = DateUtils.daysBetween(
                emprunt.getDateRetourPrevue(),
                emprunt.getDateRetourEffective()
        );

        if (retard <= 0) return 0;
        return retard * 2;
    }
}
