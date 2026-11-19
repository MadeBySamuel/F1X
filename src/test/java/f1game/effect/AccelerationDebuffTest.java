package f1game.effect;

import f1game.game.DrivingControlBase;
import f1game.game.FormulaTemplete;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.awt.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Jednoduchý unit test pre {@link AccelerationDebuff}.
 */
class AccelerationDebuffTest {

    private AccelerationDebuff debuff;
    private DummyCar car;

    @BeforeEach
    void setUp() {
        debuff = new AccelerationDebuff(100, 100);
        car = new DummyCar();
    }

    @Test
    void testApplyEffectDecreasesAcceleration() {
        double initialAcceleration = car.getCar().getAcceleration();

        debuff.applyEffect(car);

        double decreasedAcceleration = car.getCar().getAcceleration();

        assertTrue(decreasedAcceleration <= initialAcceleration,
                "Acceleration should be minimum.");
        assertTrue(decreasedAcceleration >= 1,
                "Acceleration should not fall below 1.");
        assertFalse(debuff.isEffectActive(), "Effect should be deactivated.");
    }

    // DummyCar trieda (rovnako ako predtým)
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
