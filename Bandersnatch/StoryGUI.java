package Bandersnatch;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
/**
 * The StoryGUI class creates the window, displays the story text,
 * and shows the available choices for the player to click.
 */

public class StoryGUI {

    private final StoryEngine engine;   // story logic and score tracking
    private final JFrame frame;         // main window of the game
    private final JTextArea storyText;  // where the story is displayed
    private final JPanel choicesPanel;  // area holding all choice buttons
    private final JLabel ecoLabel;      // shows eco score at the top
    private final JTextArea historyText; // shows choice history

    public StoryGUI(StoryEngine engine) {
        this.engine = engine;

        frame = new JFrame("Bandersnatch – Sustainability Adventure");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 600);
        frame.setLayout(new BorderLayout(10, 10)); // main layout with spacing

        // adds simple padding inside the window
        ((JComponent) frame.getContentPane())
                .setBorder(new EmptyBorder(10, 10, 10, 10));

        //eco score area so the player always sees their impact
        ecoLabel = new JLabel("EcoScore: 0");
        ecoLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 18));
        ecoLabel.setHorizontalAlignment(SwingConstants.CENTER);
        frame.add(ecoLabel, BorderLayout.NORTH);

        //story text where each node's description is shown
        storyText = new JTextArea();
        storyText.setLineWrap(true); // keeps text readable
        storyText.setWrapStyleWord(true);
        storyText.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 16));

        JScrollPane storyScroll = new JScrollPane(storyText); // scroll if story is long
        storyScroll.setBorder(BorderFactory.createTitledBorder("Story"));
        frame.add(storyScroll, BorderLayout.CENTER);

        // history of choices
        historyText = new JTextArea();
        historyText.setLineWrap(true);
        historyText.setWrapStyleWord(true);
        historyText.setEditable(false);
        historyText.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 12));
        historyText.setMargin(new Insets(8, 8, 8, 8));

        JScrollPane historyScroll = new JScrollPane(historyText);
        historyScroll.setBorder(BorderFactory.createTitledBorder("Your Path"));
        historyScroll.setPreferredSize(new Dimension(220, 0)); // fixed width, full height
        frame.add(historyScroll, BorderLayout.EAST);

        // panel where choice buttons will appear
        choicesPanel = new JPanel();
        choicesPanel.setLayout(new BoxLayout(choicesPanel, BoxLayout.Y_AXIS)); // vertical stacking
        choicesPanel.setBorder(new EmptyBorder(10, 10, 10, 10));

        JScrollPane choiceScroll = new JScrollPane(choicesPanel);
        choiceScroll.setBorder(BorderFactory.createTitledBorder("Your Choices"));
        choiceScroll.setPreferredSize(new Dimension(800, 170)); // height for choices
        frame.add(choiceScroll, BorderLayout.SOUTH);

        // show first screen of the story
        refreshView();

        // center the window on screen
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private void refreshView() {
        choicesPanel.removeAll(); // clear old buttons before adding new ones

        // check if story ended
        if (engine.isFinished()) {
            storyText.setText("The story has ended.\n\nYour final EcoScore: " + engine.getEcoScore());
            ecoLabel.setText("EcoScore: " + engine.getEcoScore());

            updateHistoryView(); // update the path one last time

            choicesPanel.revalidate();
            choicesPanel.repaint();
            return;
        }

        // get the current part of the story
        StoryNode node = engine.getCurrentNode();
        storyText.setText(node.getText());
        ecoLabel.setText("EcoScore: " + engine.getEcoScore());

        // update history every time we refresh
        updateHistoryView();

        int idx = 0;
        for (Choice c : node.getChoices()) {

            // each story choice becomes a button
            JButton btn = new JButton(c.getText());
            btn.setAlignmentX(Component.CENTER_ALIGNMENT);
            btn.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 14));

            final int choiceIndex = idx++; // remember which choice this button represents

            // clicking a button updates the story and score
            btn.addActionListener(e -> {
                engine.choose(choiceIndex);
                refreshView(); // refresh screen with new node
            });

            // add button to the panel
            choicesPanel.add(btn);
            choicesPanel.add(Box.createRigidArea(new Dimension(0, 8))); // space between buttons
        }

        choicesPanel.revalidate(); // refresh layout
        choicesPanel.repaint();    // redraw UI
    }

    //updates the history
    private void updateHistoryView() {
        StringBuilder sb = new StringBuilder();
        int step = 1;
        for (String entry : engine.getChoiceHistory()) {
            sb.append(step++).append(". ").append(entry).append("\n");
        }
        historyText.setText(sb.toString());
    }
}