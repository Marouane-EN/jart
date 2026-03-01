import java.awt.Color;
import java.util.Random;

public class Point implements Drawable {
    private int x, y;
    private Color color;
    private static Random rand = new Random();

    public Point(int x, int y) {
        this.x = x;
        this.y = y;
        this.color = new Color(rand.nextInt(256), rand.nextInt(256), rand.nextInt(256));
    }

    public int getX() { return x; }
    public int getY() { return y; }

    @Override
    public void draw(Displayable displayable) {
        displayable.display(x, y, color);
    }

    @Override
    public Color getColor() { return color; }

    public static Point random(int maxX, int maxY) {
        return new Point(rand.nextInt(maxX), rand.nextInt(maxY));
    }
}