package ma.bibliotheque.model;

/**
 * Interface définissant le comportement d'un document empruntable
 */
public interface Empruntable {

    void emprunter();

    void retourner();

    boolean peutEtreEmprunte();
}
