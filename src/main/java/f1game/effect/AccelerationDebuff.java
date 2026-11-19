package f1game.effect;

import f1game.game.DrivingControlBase;
import java.util.Random;
import java.util.logging.Logger;

/**
 * AccelerationDebuff efekt znižuje akceleráciu auta o náhodnú hodnotu (3–7), nikdy pod hodnotu 1.
 */

public class AccelerationDebuff extends NegativeEffect {
    private static final Logger logger = Logger.getLogger(AccelerationDebuff.class.getName());

    public AccelerationDebuff(double x, double y) {
        super(x, y);
    }

    public void applyEffect(DrivingControlBase car) {
        Random rand = new Random();
        int decrease = rand.nextInt(5) + 3; // náhodné zníženie medzi 3 a 7

        double currentAcc = car.getCar().getAcceleration();
        double newAcc = Math.max(1, currentAcc - decrease);

        logger.info(" -------------------- ");
        logger.info("Applying AccelerationDebuff:");
        logger.info("  Current acceleration: " + currentAcc);
        logger.info("  Decrease by: " + decrease);
        logger.info("  New acceleration: " + newAcc);
        logger.info(" -------------------- ");

        car.getCar().setAcceleration(newAcc);
        deactivate();
    }
}
