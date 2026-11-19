package f1game.effect;

import f1game.game.DrivingControlBase;
import f1game.game.FormulaTemplete;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.awt.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Jednoduchý unit test pre {@link SpeedDebuff}.
 */
class SpeedDebuffTest {

    private SpeedDebuff speedDebuff;
    private DummyCar car;

    @BeforeEach
    void setUp() {
        speedDebuff = new SpeedDebuff(100, 100);
        car = new DummyCar();
    }

    @Test
    void testApplyEffectDecreasesAcceleration() {
        double initialAcceleration = car.getCar().getAcceleration();

        speedDebuff.applyEffect(car);

        double decreasedAcceleration = car.getCar().getAcceleration();

        assertTrue(decreasedAcceleration <= initialAcceleration,
                "Acceleration should decrease or stay the same after SpeedDebuff.");
        assertTrue(decreasedAcceleration >= 1,
                "Acceleration should never fall below 1 after SpeedDebuff.");
        assertFalse(speedDebuff.isEffectActive(), "Effect should be deactivated after applying.");
    }

    // DummyCar trieda (rovnako ako predtým)
    static class DummyCar extends DrivingControlBase {
        private final FormulaTemplete dummyFormula = new FormulaTemplete(
                "Dummy Team", 5.0, 300.0, null, null, null, null
        );

        public DummyCar() {
            this.car = dummyFormula;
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
