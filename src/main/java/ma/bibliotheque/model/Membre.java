package ma.bibliotheque.model;

/**
 * Classe représentant un membre
 * (logique métier à compléter par le module Membres)
 */
public class Membre extends Personne {

    private int id;
    private boolean actif = true;

    public Membre(int id, String nom, String prenom, String email) {
        super(nom, prenom, email);
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public boolean isActif() {
        return actif;
    }

    public void activer() {
        this.actif = true;
    }

    public void desactiver() {
        this.actif = false;
    }
}
