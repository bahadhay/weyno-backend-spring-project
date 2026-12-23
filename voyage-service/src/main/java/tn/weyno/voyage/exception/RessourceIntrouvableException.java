package tn.weyno.voyage.exception;

/** Levée quand un bus demandé n'existe pas (-> HTTP 404). */
public class RessourceIntrouvableException extends RuntimeException {
    public RessourceIntrouvableException(String message) { super(message); }
}
