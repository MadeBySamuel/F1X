package f1game.myexception;

/**
 * Výnimka, ktorá sa vyhadzuje, ak chýba pozadie v Launcheri.
 */
public class MissingBackgroundException extends RuntimeException {

    public MissingBackgroundException(String message, Throwable cause) {
        super(message, cause);
    }
}