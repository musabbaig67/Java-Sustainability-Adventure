package Bandersnatch;

import java.util.Map;
import java.util.List;     
import java.util.ArrayList;  

/**
 * Controls the flow of the interactive story by tracking the current node,
 * updating the eco score, and handling player choices.
 */

public class StoryEngine {

    private Map<String, StoryNode> nodes;   // all story nodes loaded from the file
    private StoryNode currentNode;          // the node the player is currently on
    private int ecoScore = 0;               // tracks sustainability score
    private final List<String> choiceHistory = new ArrayList<>();  //shows history of choices

    
    public StoryEngine(String storyFilePath) {
        // load all story nodes from the text file
        nodes = StoryLoader.loadFromTxt(storyFilePath);

        // make sure the story has a starting point
        if (!nodes.containsKey("start")) 
            throw new RuntimeException("Story file missing 'start' node");

        // set the player at the starting node
        currentNode = nodes.get("start");
    }

    public StoryNode getCurrentNode() { return currentNode; }
    public int getEcoScore() { return ecoScore; }
    
    public List<String> getChoiceHistory() {
        return choiceHistory;
    }

    
    public boolean choose(int index) {
        // check if choice number is valid
        if (index < 0 || index >= currentNode.getChoices().size()) return false;

        // get the chosen option
        Choice c = currentNode.getChoices().get(index);
        
        //record what the player chose 
        String record = currentNode.getId() + " → " + c.getText();
        choiceHistory.add(record);

        // update sustainability score
        ecoScore += c.getImpact();

        // find the next story node
        String nextId = c.getNextNodeId();

        // if null → story ends
        if (nextId == null) {
            currentNode = null;
            return true;
        }

        // make sure next node exists
        if (!nodes.containsKey(nextId)) 
            throw new RuntimeException("Next node '" + nextId + "' not found");

        // move to the next part of the story
        currentNode = nodes.get(nextId);
        return true;
    }

    public boolean isFinished() { 
        return currentNode == null;  // no more story
    }
}