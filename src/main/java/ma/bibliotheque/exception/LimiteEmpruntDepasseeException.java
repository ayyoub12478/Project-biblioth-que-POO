package ma.bibliotheque.exception;

/**
 * Exception levée lorsque la limite d'emprunts est dépassée
 */
public class LimiteEmpruntDepasseeException extends Exception {

    public LimiteEmpruntDepasseeException(String message) {
        super(message);
    }
}
