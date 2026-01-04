package ma.bibliotheque.model;

public class Membre extends Personne {

    private int id;
    private boolean actif;

    public Membre(int id, String nom, String prenom, String email) {
        super(nom, prenom, email);
        this.id = id;
        this.actif = true;
    }

    public Membre(String nom, String prenom, String email) {
        super(nom, prenom, email);
        this.actif = true;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public boolean isActif() {
        return actif;
    }

    public void setActif(boolean actif) {
        this.actif = actif;
    }

    public void activer() {
        this.actif = true;
    }

    public void desactiver() {
        this.actif = false;
    }

    public boolean isValid() {
        return email != null && email.contains("@") && nom != null && !nom.isEmpty() && prenom != null && !prenom.isEmpty();
    }
}
