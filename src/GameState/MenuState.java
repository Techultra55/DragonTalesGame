package GameState;

import java.awt.*;
import java.awt.event.KeyEvent;

import TileMap.Background;

public class MenuState extends GameState {

    private Background bg;  // Background image for the menu

    private int currentChoice = 0;  // Index to track the currently selected menu option
    private String[] options = {    // Array to hold the menu options
            "Start",    // Option to start the game
            "Help",     // Option to view help or instructions
            "Quit"      // Option to exit the game
    };

    private Color titleColor;  // Color for the menu title text
    private Font titleFont;    // Font for the menu title text

    private Font font;         // Font for the menu options

    public MenuState(GameStateManager gsm) {
        this.gsm = gsm;
        try {
            // Initialize the background image and set its scrolling speed
            bg = new Background("/Backgrounds/menubg.gif", 1);
            bg.setVector(-0.1, 0);

            // Set the color and font for the title text
            titleColor = new Color(128, 0, 0);
            titleFont = new Font("Century Gothic", Font.PLAIN, 28);

            // Set the font for the menu options
            font = new Font("Arial", Font.PLAIN, 12);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Initialize the menu state
    public void init() {
    }

    // Update the background image
    public void update() {
        bg.update();
    }

    // Draw the menu state
    public void draw(java.awt.Graphics2D g) {
        // Draw the background image
        bg.draw(g);

        // Draw the menu title
        g.setColor(titleColor);
        g.setFont(titleFont);
        g.drawString("Dragon Tale", 80, 70);

        // Draw the menu options
        g.setFont(font);
        for (int i = 0; i < options.length; i++) {
            if (i == currentChoice) {
                g.setColor(Color.BLACK);  // Highlight the selected option
            } else {
                g.setColor(Color.RED);  // Set color for other options
            }
            g.drawString(options[i], 145, 140 + i * 15);
        }
    }

    // Handle menu option selection
    private void select() {
        if (currentChoice == 0) {
            gsm.setState(GameStateManager.LEVEL1STATE);
        }
        if (currentChoice == 1) {
            // Show help
        }
        if (currentChoice == 2) {
            // Quit game
            System.exit(0);
        }
    }

    // Handle key pressed events
    public void keyPressed(int k) {
        if (k == KeyEvent.VK_ENTER) {
            select();  // Select the current menu option
        }
        if (k == KeyEvent.VK_UP) {
            currentChoice--;  // Move up in the menu
            if (currentChoice == -1) {
                currentChoice = options.length - 1;
            }
        }
        if (k == KeyEvent.VK_DOWN) {
            currentChoice++;  // Move down in the menu
            if (currentChoice == options.length) {
                currentChoice = 0;
            }
        }
    }

    // Handle key released events
    public void keyReleased(int k) {
    }
}
