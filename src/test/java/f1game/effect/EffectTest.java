package f1game.effect;

import f1game.game.DrivingControlBase;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.awt.*;
import java.awt.image.BufferedImage;

import static org.junit.jupiter.api.Assertions.*;

class EffectTest {

    private PositiveEffect positiveEffect;
    private NegativeEffect negativeEffect;

    @BeforeEach
    void setUp() {
        positiveEffect = new PositiveEffect(100, 200) {
            @Override
            public void applyEffect(DrivingControlBase car) {
                // nič netestujeme tu
            }

            @Override
            public Color getColor() {
                return Color.GREEN;
            }
        };

        negativeEffect = new NegativeEffect(400, 300) {
            @Override
            public void applyEffect(DrivingControlBase car) {
                // nič netestujeme tu
            }

            @Override
            public Color getColor() {
                return Color.RED;
            }
        };
    }

    @Test
    void testInitialization() {
        assertEquals(100, positiveEffect.x);
        assertEquals(200, positiveEffect.y);
        assertTrue(positiveEffect.isEffectActive());

        assertEquals(400, negativeEffect.x);
        assertEquals(300, negativeEffect.y);
        assertTrue(negativeEffect.isEffectActive());
    }

    @Test
    void testPositiveRotation() {
        double oldAngle = positiveEffect.rotationAngle;
        positiveEffect.update(1.0);
        assertFalse(positiveEffect.rotationAngle > oldAngle, "Positive effect should rotate  clockwise.");
    }

    @Test
    void testNegativeRotation() {
        double oldAngle = negativeEffect.rotationAngle;
        negativeEffect.update(1.0);
        assertFalse(negativeEffect.rotationAngle < oldAngle, "NegativeEffect Positive effect should rotate anti clockwise.");
    }

    @Test
    void testCollisionDetection_Collision() {
        boolean collision = positiveEffect.checkIfCollisionHappened(positiveEffect.x + 20, positiveEffect.y + 20);
        assertTrue(collision, "Car should collide.");
    }

    @Test
    void testCollisionDetection_NoCollision() {
        boolean collision = positiveEffect.checkIfCollisionHappened(positiveEffect.x + 500, positiveEffect.y + 500);
        assertFalse(collision, "Car should not collide without collision.");
    }

    @Test
    void testDeactivation() {
        assertTrue(positiveEffect.isEffectActive());
        positiveEffect.deactivate();
        assertFalse(positiveEffect.isEffectActive());
    }

    @Test
    void testDrawEffectDoesNotCrash() {
        BufferedImage img = new BufferedImage(200, 200, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = img.createGraphics();
        assertDoesNotThrow(() -> positiveEffect.drawEffect(g2d));
        g2d.dispose();
    }
}
