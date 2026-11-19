package f1game.myexception;


/**
 * Vyhadzuje sa, ak sa pokúsiš nastaviť neplatný uhol zatáčania.
 */

public class InvalidSteeringAngleException extends RuntimeException {
    public InvalidSteeringAngleException(String message) {
        super(message);

    }
}
