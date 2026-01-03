package ma.bibliotheque.exception;

/**
 * Exception levée lorsqu'un livre n'est pas disponible
 */
public class LivreIndisponibleException extends Exception {
    public LivreIndisponibleException() {
        super("Le livre est indisponible.");
    }

    public LivreIndisponibleException(String message) {
        super(message);
    }
}
