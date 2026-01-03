package ma.bibliotheque.exception;

/**
 * Exception levée lorsque la limite d'emprunts est dépassée
 */
public class LimiteEmpruntDepasseeException extends Exception {
    public LimiteEmpruntDepasseeException() {
        super("Limite de 3 emprunts dépassée.");
    }

    public LimiteEmpruntDepasseeException(String message) {
        super(message);
    }
}
