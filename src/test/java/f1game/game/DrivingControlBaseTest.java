package f1game.game;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.awt.*;

import static org.junit.jupiter.api.Assertions.*;

class DrivingControlBaseTest {

    private DrivingControlBase carControl;

    @BeforeEach
    void setUp() {

        carControl = new DrivingControlBase() {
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

            @Override
            public void update(double deltaTime) {}

            @Override
            public void drawCar(Graphics g) {}
        };
    }

    @Test
    void testSetAndGetPosition() {
        carControl.setPosition(100.0, 200.0);
        assertEquals(100.0, carControl.getX());
        assertEquals(200.0, carControl.getY());
    }

    @Test
    void testSetAndGetSpeed() {
        carControl.setSpeed(150.0);
        assertEquals(150.0, carControl.getSpeed());
    }

    @Test
    void testSetAngle() {
        carControl.setAngle(45.0);
    }

    @Test
    void testAutoSlowDownWhenSpeedIsLow() throws InterruptedException {
        carControl.setSpeed(100);
        carControl.handleAutoSlowDown();


        Thread.sleep(1100);
        carControl.handleAutoSlowDown();

        assertTrue(carControl.getSpeed() < 100, "Speed should be reduced after auto slowdown.");
    }

    @Test
    void testNoAutoSlowDownWhenSpeedIsHigh() {
        carControl.setSpeed(300); // nad 250
        carControl.handleAutoSlowDown();

        assertEquals(300, carControl.getSpeed(), "Speed should not change when above LOW_SPEED_THRESHOLD.");
    }

    @Test
    void testAdjustedSteeringFactor() {
        carControl.setSpeed(100);
        double maxSpeed = 400;
        double adjusted = carControl.getAdjustedSteering(maxSpeed);

        assertTrue(adjusted > 0, "Adjusted steering should be positive.");
    }
}
