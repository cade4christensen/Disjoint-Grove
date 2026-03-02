package comprehensive;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Driver {
    /**
     * Reads a file, parses it to establish nodes, edges, and queries,
     * prints whether the queried nodes are connected or not.
     *
     * @param args
     */
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("No file provided.");
            return;
        }
        String fName = args[0];
        File file = new File(fName);
        Scanner fileScan;
        try {
            fileScan = new Scanner(file);
        } catch (FileNotFoundException e) {
            System.out.println("File not found");
            return;
        }

        Map<String, String> nodes = new HashMap<>();
        String currentLine;
        //establish nodes
        while (fileScan.hasNextLine()) {
            currentLine = fileScan.nextLine();
            if (currentLine.isEmpty())
                break;
            nodes.put(currentLine, currentLine);
        }
        //establish edges
        while (fileScan.hasNextLine()) {
            currentLine = fileScan.nextLine();
            if (currentLine.isEmpty())
                break;
            int divider = currentLine.indexOf(' ');
            String node1 = find(nodes, currentLine.substring(0, divider));
            String node2 = find(nodes, currentLine.substring(divider + 1));
            if (!node1.equals(node2))
                nodes.put(node1, node2);

        }
        //establish queries
        while (fileScan.hasNextLine()) {
            currentLine = fileScan.nextLine();
            int divider = currentLine.indexOf(' ');
            String node1 = find(nodes, currentLine.substring(0, divider));
            String node2 = find(nodes, currentLine.substring(divider + 1));
            if (node1.equals(node2))
                System.out.println("connected");
            else
                System.out.println("not connected");
        }
        fileScan.close();
    }

    /**
     * recursively finds the root of the node in a map of nodes.
     *
     * @param nodes - the map of nodes
     * @param s the data in the node
     * @return the root node
     */
    private static String find(Map<String, String> nodes, String s) {
        String node = nodes.get(s);
        if (!node.equals(s)) {
            node = find(nodes, node);
            nodes.put(s, node);
        }
        return node;
    }

}
