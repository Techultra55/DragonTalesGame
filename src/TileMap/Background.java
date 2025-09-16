package TileMap;

import Main.GamePanel;

import java.awt.*;
import java.awt.image.*;
import javax.imageio.ImageIO;

public class Background {

    private BufferedImage image;  // Image for the background

    // Position variables
    private double x;
    private double y;

    // Movement variables
    private double dx;
    private double dy;

    // Scale factor for background movement
    private double moveScale;

    // Constructor to load the background image and set its movement scale
    public Background(String s, double ms) {
        try {
            // Load the background image
            image = ImageIO.read(getClass().getResourceAsStream(s));
            moveScale = ms;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Set the position of the background image
    public void setPosition(double x, double y) {
        // Adjust position based on movement scale
        this.x = (x * moveScale) % GamePanel.WIDTH;
        this.y = (y * moveScale) % GamePanel.HEIGHT;
    }

    // Set the movement vector for the background image
    public void setVector(double dx, double dy) {
        this.dx = dx;
        this.dy = dy;
    }

    // Update the position of the background image
    public void update() {
        x += dx;
        y -= dy;
    }

    // Draw the background image to the screen
    public void draw(Graphics2D g)
    {
        // Draw the main image
        g.drawImage(image, (int)x, (int)y, null);

        // Draw additional image to create a scrolling effect
        if (x < 0)
        {
            g.drawImage(image, (int)x + GamePanel.WIDTH, (int)y, null);
        }
        if (x > 0)
        {
            g.drawImage(image, (int)x - GamePanel.WIDTH, (int)y, null);
        }
    }
}
