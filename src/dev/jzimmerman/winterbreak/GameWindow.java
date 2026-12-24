package dev.jzimmerman.winterbreak;

import javax.swing.JFrame;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import java.awt.BorderLayout;
import java.awt.GridBagLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.Dimension;

/**
 * Displays the main application window for viewing the game.
 *
 * @author jzimmerman
 */
public class GameWindow {

    // Main application window
    private JFrame frame = new JFrame("Winterbreak");

    /**
     * Creates the main game window with its default size,
     * background, character portraits, and dialogue interface.
     */
    public GameWindow() {

        // Local variables for background
        ImageIcon background = new ImageIcon("assets/backgrounds/street-1.png");
        JLabel backgroundLabel = new JLabel(background);

        // Local variables for character portraits
        ImageIcon character1 = new ImageIcon("assets/characters/character000.png");
        JLabel characterLabel1 = new JLabel(character1);
        ImageIcon character2 = new ImageIcon("assets/characters/character001.png");
        JLabel characterLabel2 = new JLabel(character2);

        // Local variables for character nameplates
        ImageIcon nameplate = new ImageIcon("assets/ui/nameplate.png");
        JLabel nameplateLabel1 = new JLabel(nameplate);
        JLabel nameplateLabel2 = new JLabel(nameplate);

        // Local variables for dialogue panel
        ImageIcon dialoguePanel = new ImageIcon("assets/ui/dialogue-panel.png");
        JLabel dialogueLabel = new JLabel(dialoguePanel);
        JTextArea dialogueArea = new JTextArea("Have you heard of Operation Winterbreak? The corporation has been trying to bury the evidence for years. Unfortunately for them, someone managed to recover the original files.");

        // Create character panels
        JPanel characterPanel1 = new JPanel(new BorderLayout(0, 5));
        JPanel characterPanel2 = new JPanel(new BorderLayout(0, 5));

        // Configure character panels
        characterPanel1.setOpaque(false);
        characterPanel2.setOpaque(false);

        // Configure character portrait alignment
        characterLabel1.setVerticalAlignment(JLabel.BOTTOM);
        characterLabel2.setVerticalAlignment(JLabel.BOTTOM);

        // Add portraits and nameplates to character panels
        characterPanel1.add(characterLabel1, BorderLayout.CENTER);
        characterPanel1.add(nameplateLabel1, BorderLayout.SOUTH);
        characterPanel2.add(characterLabel2, BorderLayout.CENTER);
        characterPanel2.add(nameplateLabel2, BorderLayout.SOUTH);

        // Configure dialogue text area
        dialogueArea.setEditable(false);
        dialogueArea.setLineWrap(true);
        dialogueArea.setWrapStyleWord(true);
        dialogueArea.setOpaque(false);
        dialogueArea.setForeground(Color.WHITE);
        dialogueArea.setFont(new Font("Monospaced", Font.PLAIN, 18));
        dialogueArea.setPreferredSize(new Dimension(580, 150));

        // Add text area to dialogue panel
        dialogueLabel.setLayout(new GridBagLayout());
        dialogueLabel.add(dialogueArea);

        // Map out assets in window
        backgroundLabel.setLayout(new BorderLayout(10, 10));
        backgroundLabel.add(characterPanel1, BorderLayout.WEST);
        backgroundLabel.add(characterPanel2, BorderLayout.EAST);
        backgroundLabel.add(dialogueLabel, BorderLayout.CENTER);

        // Configure main application window
        frame.add(backgroundLabel);
        frame.setSize(1280, 720);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.setVisible(true);
    }
}
