package f1game.myexception;

/**
 * Výnimka, ktorá sa vyhodí, ak sa efekt nepodarí správne aplikovať po kolízii.
 */
public class EffectApplicationException extends RuntimeException {
    public EffectApplicationException(String message) {
        super(message);
    }
}