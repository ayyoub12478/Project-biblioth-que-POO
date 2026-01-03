package ma.bibliotheque.model;

/**
 * Classe représentant un livre
 * (logique métier à compléter par l'étudiant du module Livres)
 */
public class Livre extends Document implements Empruntable {

    private String auteur;
    private int anneePublication;

    public Livre(String id, String titre, String auteur, int anneePublication) {
        super(id, titre);
        this.auteur = auteur;
        this.anneePublication = anneePublication;
    }

    public String getAuteur() {
        return auteur;
    }

    public int getAnneePublication() {
        return anneePublication;
    }

    @Override
    public void emprunter() {
        // à implémenter par le module Livres
    }

    @Override
    public void retourner() {
        // à implémenter par le module Livres
    }

    @Override
    public boolean peutEtreEmprunte() {
        return disponible;
    }

    @Override
    public double calculerPenaliteRetard(int joursRetard) {
        return 0;
    }
}
