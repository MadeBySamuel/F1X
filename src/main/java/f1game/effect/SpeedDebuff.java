package f1game.effect;

import f1game.game.DrivingControlBase;
import java.util.Random;
import java.util.logging.Logger;

public class SpeedDebuff extends NegativeEffect {

    /**
     * SpeedDebuff efekt znižuje aktuálnu rychlost auta o náhodnú hodnotu (100–400).
     */

    private static final Logger logger = Logger.getLogger(SpeedDebuff.class.getName());

    public SpeedDebuff(double x, double y) {
        super(x, y);
    }

    @Override
    public void applyEffect(DrivingControlBase car) {
        Random rand = new Random();
        int debuff = rand.nextInt(301) + 100; // náhodné zníženie 100 až 400

        double currentAcceleration = car.getCar().getAcceleration();
        double newAcceleration = Math.max(1, currentAcceleration - debuff);

        logger.info(" -------------------- ");
        logger.info("Applying SpeedDebuff:");
        logger.info("  Current acceleration: " + currentAcceleration);
        logger.info("  Debuff by: " + debuff);
        logger.info("  New acceleration: " + newAcceleration);
        logger.info(" -------------------- ");

        car.getCar().setAcceleration(newAcceleration);
        deactivate();
    }
}
