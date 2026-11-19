package f1game.effect;

import java.awt.*;
import java.util.Random;
/**
 * Abstraktná trieda pre všetky negatívne efekty (spomalenia).
 */

public abstract class NegativeEffect extends Effect {
    Random rand = new Random();
    double lifespan = rand.nextDouble(80) + 30;

    public NegativeEffect(double x, double y) {
        super(x, y);
    }

    @Override
    public Color getColor() {
        long time = System.currentTimeMillis() / 200;
        if (time % 2 == 0) {
            return new Color(255, 176, 0);
        } else {
            return new Color(9, 182, 37);
        }
    }

    public void update(double deltaTime) {
        lifespan -= deltaTime;
        if (lifespan <= 0) {
            deactivate();
        }
        rotationAngle += 90 * deltaTime;
    }
}
