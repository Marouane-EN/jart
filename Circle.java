
import java.awt.Color;
import java.util.Random;

public class Circle implements Drawable {

    private Point center;
    private int radius;
    private Color color;
    private static Random rand = new Random();

    public Circle(Point center, int radius) {
        this.center = center;
        this.radius = radius;
        this.color = new Color(rand.nextInt(256), rand.nextInt(256), rand.nextInt(256));
    }

    @Override
    public void draw(Displayable d) {
        int cx = center.getX();
        int cy = center.getY();

        int x = radius;
        int y = 0;

        // The standard decision parameter for the Midpoint algorithm
        int decision = 1 - radius;

        while (x >= y) {
            // Draw the 8 octants of the circle
            d.display(cx + x, cy + y, color);
            d.display(cx + y, cy + x, color);
            d.display(cx - y, cy + x, color);
            d.display(cx - x, cy + y, color);
            d.display(cx - x, cy - y, color);
            d.display(cx - y, cy - x, color);
            d.display(cx + y, cy - x, color);
            d.display(cx + x, cy - y, color);

            y++;

            // If the decision parameter is <= 0, we only move down (y)
            if (decision <= 0) {
                decision += 2 * y + 1;
            } // If it's > 0, we move down (y) AND inward (x)
            else {
                x--;
                decision += 2 * (y - x) + 1;
            }
        }
    }

    @Override
    public Color getColor() {
        return color;
    }

    public static Circle random(int maxX, int maxY) {
        int radius = rand.nextInt(Math.min(maxX, maxY) / 4);
        return new Circle(Point.random(maxX, maxY), radius);
    }
}
