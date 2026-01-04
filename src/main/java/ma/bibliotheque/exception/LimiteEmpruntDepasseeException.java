package ma.bibliotheque.exception;

public class LimiteEmpruntDepasseeException extends Exception {
    public LimiteEmpruntDepasseeException() {
        super("Limite de 3 emprunts dépassée.");
    }

    public LimiteEmpruntDepasseeException(String message) {
        super(message);
    }
}
