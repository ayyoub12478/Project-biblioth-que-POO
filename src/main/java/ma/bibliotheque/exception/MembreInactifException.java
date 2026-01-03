package ma.bibliotheque.exception;

/**
 * Exception levée lorsqu'un membre est inactif
 */
public class MembreInactifException extends Exception {

    public MembreInactifException(String message) {
        super(message);
    }
}
