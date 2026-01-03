package ma.bibliotheque.service;

import java.util.Date;

import ma.bibliotheque.dao.EmpruntDAO;
import ma.bibliotheque.dao.impl.EmpruntDAOImpl;
import ma.bibliotheque.exception.LimiteEmpruntDepasseeException;
import ma.bibliotheque.exception.LivreIndisponibleException;
import ma.bibliotheque.exception.MembreInactifException;
import ma.bibliotheque.model.Emprunt;
import ma.bibliotheque.model.Livre;
import ma.bibliotheque.model.Membre;
import ma.bibliotheque.util.DateUtils;

public class EmpruntService {

    private EmpruntDAO empruntDAO;

    public EmpruntService() {
        this.empruntDAO = new EmpruntDAOImpl();
    }

    public EmpruntService(EmpruntDAO empruntDAO) {
        this.empruntDAO = empruntDAO;
    }

    public void emprunterLivre(Livre livre, Membre membre)
            throws LivreIndisponibleException, MembreInactifException, LimiteEmpruntDepasseeException {

        if (membre == null || !membre.isActif())
            throw new MembreInactifException("Le membre est inactif");

        if (empruntDAO.countEmpruntsEnCours(membre.getId()) >= 3)
            throw new LimiteEmpruntDepasseeException("Limite d'emprunts dépassée (maximum 3)");

        if (livre == null || !livre.isDisponible())
            throw new LivreIndisponibleException("Le livre n'est pas disponible");

        Emprunt e = new Emprunt();
        e.setLivre(livre);
        e.setMembre(membre);
        e.setDateEmprunt(new Date());
        e.setDateRetourPrevue(DateUtils.plusDays(14));

        empruntDAO.save(e);
    }

    public double retournerLivre(Emprunt emprunt) {
        emprunt.setDateRetourEffective(new Date());
        double penalite = calculerPenalite(emprunt);
        empruntDAO.update(emprunt);
        return penalite;
    }

    private double calculerPenalite(Emprunt emprunt) {
        if (emprunt.getDateRetourEffective() == null) return 0;

        long retard = DateUtils.daysBetween(
                emprunt.getDateRetourPrevue(),
                emprunt.getDateRetourEffective()
        );

        if (retard <= 0) return 0;
        return retard * 2; // 2 DH par jour
    }
}
