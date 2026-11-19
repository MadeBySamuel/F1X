package f1game.effect;

import f1game.game.DrivingControlBase;
import java.awt.*;
import java.util.logging.Logger;

/**
 * Abstraktná trieda pre všetky herné efekty ako boosty a debuffy na trati.
 */
public abstract class Effect {
    protected double x, y;
    protected boolean active = true;
    private static final Logger logger = Logger.getLogger(Effect.class.getName());
    protected double rotationAngle = 0;

    public Effect(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public abstract void applyEffect(DrivingControlBase car);
    public abstract Color getColor();

    public void drawEffect(Graphics g) {
        if (!active) return;

        Graphics2D g2d = (Graphics2D) g.create();
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        g2d.setColor(getColor());

        int centerX = (int) x + 20;
        int centerY = (int) y + 20;

        g2d.rotate(Math.toRadians(rotationAngle), centerX, centerY);

        Polygon star = createStar(centerX, centerY, 20, 10, 5);
        g2d.fillPolygon(star);

        g2d.rotate(Math.toRadians(-rotationAngle), centerX, centerY);

        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Unispace", Font.BOLD, 12));
        FontMetrics fm = g2d.getFontMetrics();
        int stringWidth = fm.stringWidth("?");
        int stringHeight = fm.getAscent();
        g2d.drawString("?", centerX - stringWidth / 2, centerY + stringHeight / 3);

        g2d.dispose();
    }

    /**
     * Pomocná metóda na vytvorenie hviezdy.
     */
    private Polygon createStar(int centerX, int centerY, int outerRadius, int innerRadius, int numRays) {
        Polygon polygon = new Polygon();
        double angle = Math.PI / numRays;

        for (int i = 0; i < numRays * 2; i++) {
            double r = (i % 2 == 0) ? outerRadius : innerRadius;
            double currX = centerX + Math.cos(i * angle) * r;
            double currY = centerY + Math.sin(i * angle) * r;
            polygon.addPoint((int) currX, (int) currY);
        }
        return polygon;
    }

    /**
     * Zistí, či došlo ku kolízii auta s efektom.
     */
    public boolean checkIfCollisionHappened(double carX, double carY) {
        double centerX = x + 20;
        double centerY = y + 20;
        double dx = carX - centerX;
        double dy = carY - centerY;
        return Math.sqrt(dx * dx + dy * dy) <= 80;
    }

    public boolean isEffectActive() {
        return active;
    }

    public void deactivate() {
        this.active = false;
    }

    /**
     * Každý efekt musí implementovať svoj vlastný update (živostnosť, rotáciu...).
     */
    public abstract void update(double deltaTime);
}
