package f1game.effect;


import java.awt.*;
import java.util.Random;

/**
 * Abstraktná trieda pre všetky pozitívne efekty (zrýchlenia).
 */

public abstract class PositiveEffect extends Effect {
    Random rand = new Random();
    double lifespan = rand.nextDouble(80) + 20;


    public PositiveEffect(double x, double y) {
        super(x, y);
    }

    @Override
    public Color getColor() {
        long time = System.currentTimeMillis() / 200;

        if (time % 2 == 0) {
            return new Color(0, 236, 217);
        } else  {
            return new Color(162, 20, 165);
        }
    }

    public void update(double deltaTime) {
        lifespan -= deltaTime;
        if (lifespan <= 0) {
            deactivate();
        }
        rotationAngle -= 90 * deltaTime;

    }
}
