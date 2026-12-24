package dev.jzimmerman.winterbreak;

import javax.swing.JFrame;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import java.awt.BorderLayout;

/**
 * Displays the main application window for viewing the game.
 *
 * @author jzimmerman
 */
public class GameWindow {

    // Instantiate object reference variable
    private JFrame frame = new JFrame("Winterbreak");

    /**
     * Creates the main game window with default size, title, and background image.
     */
    public GameWindow() {
        
        // Local variables for background
        ImageIcon background = new ImageIcon("assets/backgrounds/street-1.png");
        JLabel backgroundLabel = new JLabel(background);

        // Local variables for characters
        ImageIcon character = new ImageIcon("assets/characters/characters000.png");
        JLabel characterLabel = new JLabel(character);

        // Map out assets in window
        backgroundLabel.setLayout(new BorderLayout());
        backgroundLabel.add(characterLabel, BorderLayout.WEST);
        
        frame.add(backgroundLabel);
        frame.setSize(1280, 720);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    
	
}

