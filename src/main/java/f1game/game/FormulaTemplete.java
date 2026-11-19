package f1game.game;

import javax.swing.*;

/**
 * Trieda FormulaTemplete reprezentuje F1 tím – tím má meno, model, logo, špecifikácie auta a dvoch jazdcov.
 */
public class FormulaTemplete {
    private final String f1TeamName;


    private double acceleration;
    private double maxSpeed;

    private final ImageIcon carModel;
    private final ImageIcon teamLogo;

    private F1Driver driver1;
    private F1Driver driver2;

    public FormulaTemplete(String f1TeamName, double acceleration, double maxSpeed,
                           ImageIcon teamLogo, ImageIcon carModel,
                           F1Driver driver1, F1Driver driver2) {
        this.f1TeamName = f1TeamName;
        this.acceleration = acceleration;
        this.maxSpeed = maxSpeed;
        this.teamLogo = teamLogo;
        this.carModel = carModel;
        this.driver1 = driver1;
        this.driver2 = driver2;
    }

    // Gettery
    public String getF1teamName() { return f1TeamName; }
    public double getAcceleration() { return acceleration; }
    public double getMaxSpeed() { return maxSpeed; }
    public ImageIcon getCarModel() { return carModel; }
    public ImageIcon getTeamLogo() { return teamLogo; }
    public F1Driver getDriver1() { return driver1; }
    public F1Driver getDriver2() { return driver2; }

    public void setDrivers(F1Driver driver1, F1Driver driver2) {
        this.driver1 = driver1;
        this.driver2 = driver2;
    }

    public void setMaxSpeed(int maxSpeed) {
        this.maxSpeed = maxSpeed;
    }

    public void setAcceleration(double acceleration) {
        this.acceleration = acceleration;
    }

}