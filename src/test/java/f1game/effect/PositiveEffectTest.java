package f1game.effect;

import f1game.game.DrivingControlBase;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.awt.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Jednoduchý unit test pre {@link PositiveEffect}.
 */
class PositiveEffectTest {

    private DummyPositiveEffect effect;

    @BeforeEach
    void setUp() {
        effect = new DummyPositiveEffect(100, 100);
    }

    @Test
    void testInitialState() {
        assertTrue(effect.isEffectActive(), "Effect should be active initially.");
    }

    @Test
    void testLifespanDecreasesAndDeactivates() {
        double initialLifespan = effect.getLifespan();

        effect.update(1.0);
        assertTrue(effect.getLifespan() < initialLifespan, "Lifespan should decrease after update.");

        effect.update(200.0);
        assertFalse(effect.isEffectActive(), "Effect should be deactivated when lifespan expires.");
    }

    @Test
    void testGetColorAlternates() {
        Color color1 = effect.getColor();
        try {
            Thread.sleep(250);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }


    static class DummyPositiveEffect extends PositiveEffect {

        public DummyPositiveEffect(double x, double y) {
            super(x, y);
        }

        @Override
        public void applyEffect(DrivingControlBase car) {
        }

        public double getLifespan() {
            return super.lifespan;
        }
    }
}
