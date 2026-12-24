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
        ImageIcon character1 = new ImageIcon("assets/characters/character000.png");
        JLabel characterLabel1 = new JLabel(character1);
        ImageIcon character2 = new ImageIcon("assets/characters/character001.png");
        JLabel characterLabel2 = new JLabel(character2);

        // Local variables for UI
        ImageIcon dialoguePanel = new ImageIcon("assets/ui/dialogue-panel.png");
        JLabel dialogueLabel = new JLabel(dialoguePanel);

        // Map out assets in window
        backgroundLabel.setLayout(new BorderLayout());
        backgroundLabel.add(characterLabel1, BorderLayout.WEST);
        backgroundLabel.add(characterLabel2, BorderLayout.EAST);
        backgroundLabel.add(dialogueLabel, BorderLayout.CENTER);
        
        frame.add(backgroundLabel);
        frame.setSize(1280, 720);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.setVisible(true);
    }

    
	
}

