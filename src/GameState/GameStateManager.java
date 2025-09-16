package GameState;

import java.util.*;

public class GameStateManager {

    // List to hold different game states
    private GameState[] gameStates;

    // Index of the current active game state
    private int currentState;

    // Constants to define different game states
    public static final int NUMGAMESTATE=2;
    public static final int MENUSTATE = 0;
    public static final int LEVEL1STATE = 1;

    public GameStateManager() {
        // Initialize the game states list and set the initial state to MENUSTATE
        gameStates = new GameState[NUMGAMESTATE];
        currentState = MENUSTATE;

        loadState(currentState);
    }

    private void loadState(int state)
    {
        if(state == MENUSTATE)
            gameStates[state] = new MenuState(this);
        if(state == LEVEL1STATE)
            gameStates[state] = new Level1State(this);
    }

    private void unloadState(int state)
    {
        gameStates[state] = null;
    }

    // Method to switch between different game states
    public void setState(int state) {
        unloadState(currentState);
        currentState = state;
        loadState(currentState);


        // Initialize the new state
        //gameStates[currentState].init();
    }

    // Update the current game state
    public void update() {
       try {
           gameStates[currentState].update();
       }
       catch (Exception e) {

       }
    }

    // Draw the current game state
    public void draw(java.awt.Graphics2D g) {
       try{
           gameStates[currentState].draw(g);
       } catch (Exception e) {

       }
    }

    // Handle key pressed events
    public void keyPressed(int k) {
        gameStates[currentState].keyPressed(k);
    }

    // Handle key released events
    public void keyReleased(int k) {
        gameStates[currentState].keyReleased(k);
    }
}
