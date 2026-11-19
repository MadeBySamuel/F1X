package f1game.game;

import java.awt.*;
/**
 * Abstraktná trieda definujúca základné správanie ovládania vozidla v hre.
 * Obsahuje logiku pre pohyb auta, riadenie, automatické spomaľovanie a základné fyzikálne parametre.
 * Trieda ako UserInput dedi na riadenie pohybu hráča.
 */

public abstract class DrivingControlBase implements DrivingControls {

    protected double carX, carY;
    protected double angle;

    protected FormulaTemplete car;

    protected double speed;
    protected double steeringAngle;

    protected final double wheelBase = 30.0;
    protected final int MAX_STEERING_ANGLE = 30;
    protected final double BASE_STEERING_INCREMENT = 2.5;

    protected final double LOW_SPEED_THRESHOLD = 250;
    protected final long AUTO_SLOWDOWN_DELAY_MS = 1000;
    protected long lowSpeedStartTime = -1;

    public abstract void update(double deltaTime);
    public abstract void drawCar(Graphics g);

    public double getX() { return carX; }
    public double getY() { return carY; }
    public double getSpeed() { return speed; }

    public void setPosition(double x, double y) {
        this.carX = x;
        this.carY = y;
    }

    public void setAngle(double angle) {
        this.angle = angle;
    }

    protected void handleAutoSlowDown() {
        if (speed < LOW_SPEED_THRESHOLD) {
            if (lowSpeedStartTime == -1) {
                lowSpeedStartTime = System.currentTimeMillis();
            } else if (System.currentTimeMillis() - lowSpeedStartTime >= AUTO_SLOWDOWN_DELAY_MS) {
                speed *= 0.95;
                if (speed < 0.1) speed = 0;
            }
        } else {
            lowSpeedStartTime = -1;
        }
    }

     public double getAdjustedSteering(double maxSpeed) {
        double factor = 1.0 - Math.min(speed / maxSpeed, 1.0);
        return BASE_STEERING_INCREMENT * (0.3 + 0.7 * factor);
    }

    public void setSpeed(double speed) {
        this.speed = speed;
    }


    public FormulaTemplete getCar() {
        return car;
    }
}
