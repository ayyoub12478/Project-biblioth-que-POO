package ma.bibliotheque.model;

/**
 * Classe abstraite représentant un document de la bibliothèque
 */
public abstract class Document {

    protected String id;
    protected String titre;
    protected boolean disponible = true;

    public Document(String id, String titre) {
        this.id = id;
        this.titre = titre;
    }

    public String getId() {
        return id;
    }

    public String getTitre() {
        return titre;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    /**
     * Méthode abstraite à implémenter par les sous-classes
     */
    public abstract double calculerPenaliteRetard(int joursRetard);
}
