package f1game.game;

/**
 * Rozhranie DrivingControls definuje základné ovládacie prvky pre vozidlo v hre F1.
 * Obsahuje metódy na zrýchľovanie, brzdenie, otáčanie, aktivovanie DRS a pitstop.
 */

public interface DrivingControls {
    void accelerate(double deltaTime);
    void breaking(double deltaTime);
    void turnLeft(double deltaTime);
    void turnRight(double deltaTime);
    void resetSteering(double deltaTime);
    double getAdjustedSteering(double deltaTime);
}
