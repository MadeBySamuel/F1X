package f1game.myexception;

public class InvalidRaceSetupException extends RuntimeException {
    public InvalidRaceSetupException(String message) {
        super(message);
    }
}
