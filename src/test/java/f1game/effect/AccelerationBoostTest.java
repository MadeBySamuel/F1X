package f1game.effect;

import f1game.game.DrivingControlBase;
import f1game.game.FormulaTemplete;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.awt.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Jednoduchý unit test pre {@link AccelerationBoost}.
 */
class AccelerationBoostTest {

    private AccelerationBoost boost;
    private DummyCar car;

    @BeforeEach
    void setUp() {
        boost = new AccelerationBoost(100, 100);
        car = new DummyCar();
    }

    @Test
    void testApplyEffectIncreasesAcceleration() {
        double initialAcceleration = car.getCar().getAcceleration();

        boost.applyEffect(car);

        double boostedAcceleration = car.getCar().getAcceleration();

        assertTrue(boostedAcceleration > initialAcceleration,
                "Acceleration should increase after applying AccelerationBoost.");

        assertFalse(boost.isEffectActive(), "Effect should be deactivated after applying.");
    }

    // Pomocná trieda simulujúca DrivingControlBase
    static class DummyCar extends DrivingControlBase {

        public DummyCar() {
            this.car = new FormulaTemplete(
                    "Dummy Team", 5.0, 100.0, null, null, null, null
            );
        }

        @Override
        public void update(double deltaTime) {
        }

        @Override
        public void drawCar(Graphics g) {

        }


        @Override
        public void accelerate(double deltaTime) {

        }

        @Override
        public void breaking(double deltaTime) {

        }

        @Override
        public void turnLeft(double deltaTime) {

        }

        @Override
        public void turnRight(double deltaTime) {

        }

        @Override
        public void resetSteering(double deltaTime) {

        }
    }
}

