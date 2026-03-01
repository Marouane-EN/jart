
import java.awt.Color;
import java.util.Random;

public class Triangle implements Drawable {

    private Line[] lines;
    private Color color;
    private static Random rand = new Random();

    public Triangle(Point p1, Point p2, Point p3) {
        this.lines = new Line[]{
            new Line(p1, p2), new Line(p2, p3), new Line(p3, p1)
        };

        // 1. Generate ONE random color for the entire triangle
        this.color = new Color(rand.nextInt(256), rand.nextInt(256), rand.nextInt(256));

        // 2. Force all three lines to match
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
