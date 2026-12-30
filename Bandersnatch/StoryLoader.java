package Bandersnatch;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.HashMap;
import java.util.Map;

/**
 * Loads story nodes from a text file and builds a map of StoryNode objects.
 */

public class StoryLoader {

    public static Map<String, StoryNode> loadFromTxt(String path) {

        // stores all story nodes found in the file
        Map<String, StoryNode> nodes = new HashMap<>();

        try (BufferedReader br = new BufferedReader(new FileReader(path))) {

            String line;
            StoryNode currentNode = null; // node being built right now
            String currentId = null;      // the ID of that node

            while ((line = br.readLine()) != null) {

                line = line.trim();

                // skip empty lines and comments in the file

                // start of a new story node
                if (line.startsWith("NODE ")) {
                    currentId = line.substring(5).trim();
                    currentNode = new StoryNode(currentId, "");
                    continue;
                }

                // sets the text shown for this node
                if (line.startsWith("TEXT ")) {
                    if (currentNode == null) throw new RuntimeException("TEXT outside node");
                    currentNode.setText(line.substring(5).trim());
                    continue;
                }
                // adds a choice option to the node
                if (line.startsWith("CHOICE ")) {
                    if (currentNode == null) throw new RuntimeException("CHOICE outside node");

                    String content = line.substring(7).trim();
                    String[] parts = content.split("\\|");

                    String choiceText = parts[0].trim(); // text shown to player
                    int impact = 0;                      // eco score effect
                    String next = null;                  // next node ID

                    // process any extra info inside the choice line
                    for (String p : parts) {
                        p = p.trim();

                        if (p.startsWith("impact="))
                            impact = Integer.parseInt(p.substring(7).trim());

                        if (p.startsWith("next=")) {
                            next = p.substring(5).trim();
                            if (next.equalsIgnoreCase("end"))
                                next = null; // null means story ends
                        }
                    }

                    currentNode.addChoice(new Choice(choiceText, impact, next));
                    continue;
                }

                // node definition complete → store it
                if (line.equals("ENDNODE")) {
                    if (currentNode == null) throw new RuntimeException("ENDNODE without NODE");
                    nodes.put(currentId, currentNode);
                    currentNode = null;
                    currentId = null;
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to load story: " + e.getMessage());
        }

        return nodes; // return all story nodes read from file
    }
}
