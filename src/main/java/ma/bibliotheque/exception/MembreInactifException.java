package ma.bibliotheque.exception;


public class MembreInactifException extends Exception {
public MembreInactifException() {
        super("Le membre est inactif.");
    }

    public MembreInactifException(String message) {
        super(message);
    }
}
