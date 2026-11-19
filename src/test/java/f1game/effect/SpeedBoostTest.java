package f1game.effect;

import f1game.game.DrivingControlBase;
import f1game.game.FormulaTemplete;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.awt.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Jednoduchý unit test pre {@link SpeedBoost}.
 */
class SpeedBoostTest {

    private SpeedBoost speedBoost;
    private DummyCar car;

    @BeforeEach
    void setUp() {
        speedBoost = new SpeedBoost(100, 100);
        car = new DummyCar();
    }

    @Test
    void testApplyEffectIncreasesSpeed() {
        double initialSpeed = car.getSpeed();

        speedBoost.applyEffect(car);

        double boostedSpeed = car.getSpeed();

        assertTrue(boostedSpeed > initialSpeed, "Speed should increase after applying SpeedBoost.");
        assertFalse(speedBoost.isEffectActive(), "Effect should be deactivated after applying.");
    }

    static class DummyCar extends DrivingControlBase {

        public DummyCar() {
            this.car = new FormulaTemplete(
                    "Dummy Team", 5.0, 100.0, null, null, null, null
            );
            this.speed = 100.0;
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
