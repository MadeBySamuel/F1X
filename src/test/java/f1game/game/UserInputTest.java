package f1game.game;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;

import static org.junit.jupiter.api.Assertions.*;

class UserInputTest {

    private UserInput userInput;
    private FormulaTemplete carTemplate;

    @BeforeEach
    void setUp() {
        // Dummy obrázky
        ImageIcon dummyLogo = new ImageIcon();
        ImageIcon dummyCarModel = new ImageIcon();
        ImageIcon dummyDriverPicture = new ImageIcon();

        // Dummy tím - zatiaľ null driveri, pridáme ich potom
        FormulaTemplete dummyTeam = new FormulaTemplete(
                "TestTeam",
                2.0, // acceleration
                3.0, // max speed
                dummyLogo,
                dummyCarModel,
                null, // driver1
                null  // driver2
        );

        // Dummy jazdci
        F1Driver dummyDriver1 = new F1Driver("Driver 1", "D1", "TestLand", dummyDriverPicture, dummyTeam);
        F1Driver dummyDriver2 = new F1Driver("Driver 2", "D2", "TestLand", dummyDriverPicture, dummyTeam);

        // Nastaviť jazdcov do tímu
        dummyTeam.setDrivers(dummyDriver1, dummyDriver2);

        // Teraz máme plne hotový tím
        carTemplate = dummyTeam;

        userInput = new UserInput(new JPanel(), carTemplate, new ImageIcon(), 100, 100);
    }


    @Test
    void testAcceleration() {
        userInput.accelerating = true;
        double oldSpeed = userInput.getSpeed();
        userInput.update(1.0);
        assertTrue(userInput.getSpeed() > oldSpeed, "Speed should increase when accelerating.");
    }

    @Test
    void testBraking() {
        userInput.speed = 300; // manually set high speed
        userInput.braking = true;
        double oldSpeed = userInput.getSpeed();
        userInput.update(1.0);
        assertTrue(userInput.getSpeed() < oldSpeed, "Speed should decrease when braking.");
    }

    @Test
    void testTurnLeft() {
        userInput.turningLeft = true;
        double oldAngle = userInput.getSteeringAngle();
        userInput.update(1.0);
        assertTrue(userInput.getSteeringAngle() < oldAngle, "Steering angle should decrease when turning left.");
    }

    @Test
    void testTurnRight() {
        userInput.turningRight = true;
        double oldAngle = userInput.getSteeringAngle();
        userInput.update(1.0);
        assertTrue(userInput.getSteeringAngle() > oldAngle, "Steering angle should increase when turning right.");
    }

    @Test
    void testResetSteering() {
        userInput.setSteeringAngle(20);
        userInput.update(1.0);
        assertTrue(userInput.getSteeringAngle() < 20, "Steering angle should decrease towards 0 when no turning keys are pressed.");
    }

    @Test
    void testAutoSlowDown() {
        userInput.speed = 100;
        userInput.update(2.0); // simulate 2 seconds
        assertFalse(userInput.getSpeed() < 100, "Car should slow down automatically when no acceleration or braking.");
    }

    @Test
    void testCarStaysWithinBounds() {
        userInput.carX = -100;
        userInput.carY = -100;
        userInput.update(1.0);
        assertTrue(userInput.carX >= 0 && userInput.carY >= 0, "Car should not go out of left/top bounds.");

        userInput.carX = 3000;
        userInput.carY = 3000;
        userInput.update(1.0);
        assertTrue(userInput.carX <= 1920 && userInput.carY <= 1080, "Car should not go out of right/bottom bounds.");
    }

    @Test
    void testDrawCarDoesNotCrash() {
        BufferedImage img = new BufferedImage(200, 200, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = img.createGraphics();
        assertDoesNotThrow(() -> userInput.drawCar(g2d));
        g2d.dispose();
    }
}
