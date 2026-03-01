import java.awt.Color;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;

public class Image implements Displayable {
    private BufferedImage img;
    private int width;
    private int height;

    public Image(int width, int height) {
        this.width = width;
        this.height = height;
        // Create an image with a black background
        this.img = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                img.setRGB(x, y, Color.BLACK.getRGB());
            }
        }
    }

    public int getWidth() { return width; }
    public int getHeight() { return height; }

    @Override
    public void display(int x, int y, Color color) {
        // Protect against drawing outside the canvas
        if (x >= 0 && x < width && y >= 0 && y < height) {
            img.setRGB(x, y, color.getRGB());
        }
    }

    @Override
    public void save(String filename) {
        try {
            File outputFile = new File(filename);
            ImageIO.write(img, "png", outputFile);
            System.out.println("Image successfully saved to: " + outputFile.getAbsolutePath());
        } catch (Exception e) {
            System.out.println("Error saving image: " + e.getMessage());
        }
    }
}