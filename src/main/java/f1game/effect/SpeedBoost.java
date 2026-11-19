package f1game.effect;

import f1game.game.DrivingControlBase;
import java.util.Random;
import java.util.logging.Logger;

/**
 * AccelerationBoost efekt zvyšuje rýchlosť auta o náhodnú hodnotu (20–59).
 */

public class SpeedBoost extends PositiveEffect {
    private static final Logger logger = Logger.getLogger(SpeedBoost.class.getName());

    public SpeedBoost(double x, double y) {
        super(x, y);
    }

    @Override
    public void applyEffect(DrivingControlBase car) {
        Random rand = new Random();
        int boost = rand.nextInt(40) + 20;

        double currentSpeed = car.getSpeed();
        double newSpeed = currentSpeed + boost;

        logger.info(" -------------------- ");
        logger.info("Applying SpeedBoost:");
        logger.info("  Current speed: " + currentSpeed);
        logger.info("  Boost by: " + boost);
        logger.info("  New speed: " + newSpeed);
        logger.info(" -------------------- ");

        car.setSpeed(newSpeed);
        deactivate();
    }
}
