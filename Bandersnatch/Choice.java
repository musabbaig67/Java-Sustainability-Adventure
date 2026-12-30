package Bandersnatch;

/**
 * Represents a single choice the player can make, including its text,
 * score impact, and the ID of the next story node.
 */

public class Choice {

    private final String text;        // the option shown to the player
    private final int impact;         // effect this choice has on the story score
    private final String nextNodeId;  // where this choice leads (null means story ends)

    public Choice(String text, int impact, String nextNodeId) {
        this.text = text;             // save the choice text
        this.impact = impact;         // save the impact value
        this.nextNodeId = nextNodeId; // save the next node's ID
    }

    public String getText() { return text; }
    public int getImpact() { return impact; }
    public String getNextNodeId() { return nextNodeId; }
}