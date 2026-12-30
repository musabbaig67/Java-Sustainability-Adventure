package Bandersnatch;

import javax.swing.SwingUtilities;

/**
 * The entry point of the program. It loads the story and starts the GUI.
 */

public class Main {

    public static void main(String[] args) {
        // Run the GUI on the Swing event thread
        SwingUtilities.invokeLater(() -> {

            // Load the story from the text file
            StoryEngine engine = new StoryEngine("story.txt");

            // Start the game window
            new StoryGUI(engine);
        });
    }
}