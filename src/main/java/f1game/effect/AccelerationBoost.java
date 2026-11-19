package f1game.effect;

import f1game.game.DrivingControlBase;

import java.util.Random;
import java.util.logging.Logger;

/**
 * AccelerationBoost efekt zvyšuje akceleráciu auta o náhodnú hodnotu (3–7).
 */

public class AccelerationBoost extends PositiveEffect {
    private static final Logger logger = Logger.getLogger(AccelerationBoost.class.getName());

        public AccelerationBoost(double x, double y) {
            super(x, y);
        }

    @Override
    public void applyEffect(DrivingControlBase car) {
        Random rand = new Random();
        int speed = rand.nextInt(5) + 3;



        double currentAcc = car.getCar().getAcceleration();
        logger.info("  Acceleration: " + currentAcc);
        double newAcc = currentAcc + speed;
        car.getCar().setAcceleration(newAcc);


        logger.info(" -------------------- ");
        logger.info("Applying AccelerationBoost:");
        logger.info("  Current acceleration: " + currentAcc);
        logger.info("  Decrease by: " + speed);
        logger.info("  New acceleration: " + newAcc);
        logger.info(" -------------------- ");
        deactivate();
    }

}


