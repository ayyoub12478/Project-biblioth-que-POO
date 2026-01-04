package ma.bibliotheque.exception;


public class LivreIndisponibleException extends Exception {
    public LivreIndisponibleException() {
        super("Le livre est indisponible.");
    }

    public LivreIndisponibleException(String message) {
        super(message);
    }
}
