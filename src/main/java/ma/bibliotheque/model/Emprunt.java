package ma.bibliotheque.model;

import java.time.LocalDate;

/**
 * Classe représentant un emprunt de livre
 */
public class Emprunt {

    private Livre livre;
    private Membre membre;
    private LocalDate dateEmprunt;
    private LocalDate dateRetourPrevue;
    private boolean termine = false;

    public Emprunt(Livre livre, Membre membre, LocalDate dateRetourPrevue) {
        this.livre = livre;
        this.membre = membre;
        this.dateEmprunt = LocalDate.now();
        this.dateRetourPrevue = dateRetourPrevue;
    }

    public Livre getLivre() {
        return livre;
    }

    public Membre getMembre() {
        return membre;
    }

    public LocalDate getDateEmprunt() {
        return dateEmprunt;
    }

    public LocalDate getDateRetourPrevue() {
        return dateRetourPrevue;
    }

    public boolean isTermine() {
        return termine;
    }

    public void terminer() {
        this.termine = true;
        livre.retourner();
    }

    public boolean estEnRetard() {
        return !termine && LocalDate.now().isAfter(dateRetourPrevue);
    }
}
