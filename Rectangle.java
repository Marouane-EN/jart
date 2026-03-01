
import java.awt.Color;
import java.util.Random;

public class Rectangle implements Drawable {

    private Line[] lines;
    private Color color;
    private static Random rand = new Random();

    public Rectangle(Point p1, Point p2) {
        Point p3 = new Point(p2.getX(), p1.getY());
        Point p4 = new Point(p1.getX(), p2.getY());

        this.lines = new Line[]{
            new Line(p1, p3), new Line(p3, p2),
            new Line(p2, p4), new Line(p4, p1)
        };

        // 1. Generate ONE random color for the entire rectangle
        this.color = new Color(rand.nextInt(256), rand.nextInt(256), rand.nextInt(256));

        // 2. Force every single line in this rectangle to use that exact color!
        for (Line line : lines) {
            line.setColor(this.color);
        }
    }

    @Override
    public void draw(Displayable displayable) {
        for (Line line : lines) {
            line.draw(displayable);
        }
    }

    @Override
    public Color getColor() {
        return color;
    }
}
