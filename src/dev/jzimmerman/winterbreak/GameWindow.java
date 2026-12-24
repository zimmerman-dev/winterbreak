package dev.jzimmerman.winterbreak;

import javax.swing.JFrame;
/**
 * Displays the main application window for viewing the game.
 *
 * @author jzimmerman
 */
public class GameWindow {

    // Instantiate object reference variable
    private JFrame frame = new JFrame("Winterbreak");

    public GameWindow() {
        frame.setSize(1280, 720);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
	
}

