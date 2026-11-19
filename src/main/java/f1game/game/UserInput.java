package f1game.game;

import f1game.myexception.InvalidSteeringAngleException;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.logging.Logger;
/**
 * Trieda UserInput spracováva ovládanie hráča pomocou klávesnice a riadi pohyb formulového auta.
 * Dedí základné pohybové správanie z DrivingControlBase a implementuje akceleráciu, brzdenie a zatáčanie.
 * Obsahuje taktiež metódy na vykresľovanie auta na hernú obrazovku s rotáciou podľa aktuálneho uhla.
 */

public class UserInput extends DrivingControlBase {

    private static final Logger logger = Logger.getLogger(UserInput.class.getName());

    private final FormulaTemplete car;
    private final ImageIcon carImage;

    boolean accelerating = false;
    boolean braking = false;
    boolean turningLeft = false;
    boolean turningRight = false;

    public UserInput(JPanel panel, FormulaTemplete car, ImageIcon carImage, double startX, double startY) {
        this.car = car;
        this.carImage = carImage;
        this.carX = startX;
        this.carY = startY;

        panel.setFocusable(true);
        panel.setFocusTraversalKeysEnabled(false);
        panel.requestFocusInWindow();

        panel.addKeyListener(new KeyListener() {
            public void keyPressed(KeyEvent e) {
                switch (e.getKeyCode()) {
                    case KeyEvent.VK_UP, KeyEvent.VK_W -> accelerating = true;
                    case KeyEvent.VK_DOWN, KeyEvent.VK_S -> braking = true;
                    case KeyEvent.VK_LEFT, KeyEvent.VK_A -> turningLeft = true;
                    case KeyEvent.VK_RIGHT, KeyEvent.VK_D -> turningRight = true;
                }
            }
            public void keyReleased(KeyEvent e) {
                switch (e.getKeyCode()) {
                    case KeyEvent.VK_UP, KeyEvent.VK_W -> accelerating = false;
                    case KeyEvent.VK_DOWN, KeyEvent.VK_S -> braking = false;
                    case KeyEvent.VK_LEFT, KeyEvent.VK_A -> turningLeft = false;
                    case KeyEvent.VK_RIGHT, KeyEvent.VK_D -> turningRight = false;
                }
            }
            public void keyTyped(KeyEvent e) {}
        });
    }

    private double getCurrentMaxSpeed() {
        return car.getMaxSpeed() * 100;
    }

    @Override
    public void update(double deltaTime) {
        if (turningLeft) turnLeft(deltaTime);
        if (turningRight) turnRight(deltaTime);
        if (!turningLeft && !turningRight) resetSteering(deltaTime);
        if (accelerating) accelerate(deltaTime);
        if (braking) breaking(deltaTime);
        handleAutoSlowDown();
        moveCar(deltaTime);
    }

    private void moveCar(double deltaTime) {
        if (Math.abs(steeringAngle) > 1e-4) {
            double turningRadius = wheelBase / Math.tan(Math.toRadians(steeringAngle));
            double angularVelocity = speed / turningRadius;
            angle += Math.toDegrees(angularVelocity * deltaTime);
        }

        double rad = Math.toRadians(angle);
        carX += speed * Math.cos(rad) * deltaTime;
        carY += speed * Math.sin(rad) * deltaTime;

        carX = Math.max(0, Math.min(1920, carX));
        carY = Math.max(0, Math.min(1080, carY));

        if (carX <= 0 || carX >= 1920 || carY <= 0 || carY >= 1080) {
            logger.warning("Car is out of bounds: (" + carX + ", " + carY + ")");
        }

    }

    @Override
    public void accelerate(double deltaTime) {
        double acc = car.getAcceleration() * 100;
        if (acc < 0.05) return;
        speed += acc * deltaTime;
        if (speed > getCurrentMaxSpeed()) speed = getCurrentMaxSpeed();
    }

    @Override
    public void breaking(double deltaTime) {
        double acc = car.getAcceleration() * 100;
        speed -= acc * deltaTime * 4.1;
        if (speed < 0) speed = 0;
    }

    @Override
    public void turnLeft(double deltaTime) {
        steeringAngle -= getAdjustedSteering(getCurrentMaxSpeed()) * deltaTime * 60;
        if (steeringAngle < -MAX_STEERING_ANGLE) steeringAngle = -MAX_STEERING_ANGLE;
    }

    @Override
    public void turnRight(double deltaTime) {
        steeringAngle += getAdjustedSteering(getCurrentMaxSpeed()) * deltaTime * 60;
        if (steeringAngle > MAX_STEERING_ANGLE) steeringAngle = MAX_STEERING_ANGLE;
    }

    @Override
    public void resetSteering(double deltaTime) {
        double steerChange = getAdjustedSteering(getCurrentMaxSpeed()) * deltaTime * 60;
        if (steeringAngle > 0) {
            steeringAngle -= steerChange;
            if (steeringAngle < 0) steeringAngle = 0;
        } else if (steeringAngle < 0) {
            steeringAngle += steerChange;
            if (steeringAngle > 0) steeringAngle = 0;
        }
    }



    @Override
    public void drawCar(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;
        int imgWidth = 67;
        int imgHeight = 64;
        int drawX = (int) Math.round(carX);
        int drawY = (int) Math.round(carY);
        int centerX = drawX + imgWidth / 2;
        int centerY = drawY + imgHeight / 2;

        g2d.translate(centerX, centerY);
        g2d.rotate(Math.toRadians(angle));
        g2d.drawImage(carImage.getImage(), -imgWidth / 2, -imgHeight / 2, imgWidth, imgHeight, null);
        g2d.rotate(-Math.toRadians(angle));
        g2d.translate(-centerX, -centerY);
    }

    public FormulaTemplete getCar() {
        return car;
    }

    public double getSteeringAngle() {
        return steeringAngle;
    }

    public void setSteeringAngle(int steeringAngle) {
        if (steeringAngle < -MAX_STEERING_ANGLE || steeringAngle > MAX_STEERING_ANGLE) {
            throw new InvalidSteeringAngleException("Steering angle " + steeringAngle + " out of range of max Steering angle. ");
        }
        this.steeringAngle = steeringAngle;
    }
}
