package Main;

import GameState.GameStateManager;

import javax.swing.JPanel;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;

public class GamePanel extends JPanel implements Runnable, KeyListener {

    // Game Dimensions
    public static final int WIDTH = 320;
    public static final int HEIGHT = 240;
    public static final int SCALE = 2;

    // Game thread
    private Thread thread;
    private boolean running;
    private int FPS = 60;
    private long targetTime = 1000 / FPS;

    // Game background
    private BufferedImage image;
    private Graphics2D g;

    // Game State Manager
    private GameStateManager gsm;

    public GamePanel() {
        super();
        // Set the preferred size of the game panel
        setPreferredSize(new Dimension(WIDTH * SCALE, HEIGHT * SCALE));
        setFocusable(true);
        requestFocus();
    }

    public void addNotify() {
        super.addNotify();
        if (thread == null) {
            // Initialize and start the game thread
            thread = new Thread(this);
            addKeyListener(this);
            thread.start();
        }
    }

    private void init() {
        // Initialize the game components
        image = new BufferedImage(WIDTH, HEIGHT, BufferedImage.TYPE_INT_RGB);
        g = (Graphics2D) image.getGraphics();
        running = true;

        // Initialize the game state manager
        gsm = new GameStateManager();
    }

    public void run() {
        // Start the game initialization
        init();

        long start;
        long elapsed;
        long wait;

        // Main game loop
        while (running) {
            start = System.nanoTime();

            // Update game state and render
            update();
            draw();
            drawToScreen();

            elapsed = System.nanoTime() - start;
            wait = targetTime - elapsed / 1000000;

            if(wait < 0) wait = 5;

            try {
                // Pause to maintain the target frame rate
                Thread.sleep(wait);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private void update() {
        // Update game state
        gsm.update();
    }

    private void draw() {
        // Draw game elements
        gsm.draw(g);
    }

    private void drawToScreen() {
        // Draw the buffered image to the screen
        Graphics g2 = getGraphics();
        g2.drawImage(image, 0, 0, WIDTH * SCALE, HEIGHT * SCALE, null);
        g2.dispose();
    }

    public void keyTyped(KeyEvent key) {
        // Handle key typed event
    }

    public void keyPressed(KeyEvent key) {
        // Handle key pressed event
        gsm.keyPressed(key.getKeyCode());
    }

    public void keyReleased(KeyEvent key) {
        // Handle key released event
        gsm.keyReleased(key.getKeyCode());
    }
}
