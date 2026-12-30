package Bandersnatch;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents one point in the story, containing text and a list of choices.
 */

public class StoryNode {

    private String id;           // unique name for this point in the story
    private String text;         // story text shown to the player
    private final List<Choice> choices;  // options the player can pick

    public StoryNode(String id, String text) {
        this.id = id;            // set the node's ID
        this.text = text;        // set the story text
        this.choices = new ArrayList<>(); // start with no choices
    }

    public String getId() { return id; }
    public String getText() { return text; }
    public void setText(String text) { this.text = text; }
    public List<Choice> getChoices() { return choices; }

    public void addChoice(Choice c) { 
        choices.add(c);          // add a new possible option
    }

    public boolean isEnding() {
        return false;            // placeholder for checking if story ends here
    }
}