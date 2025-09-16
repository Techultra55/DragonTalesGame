package GameState;

public abstract class GameState {

    // Reference to the GameStateManager
    protected GameStateManager gsm;

    // Initialize the game state
    public abstract void init();

    // Update the game state logic
    public abstract void update();

    // Render the game state to the screen
    public abstract void draw(java.awt.Graphics2D g);

    // Handle key press events
    public abstract void keyPressed(int k);

    // Handle key release events
    public abstract void keyReleased(int k);
}
