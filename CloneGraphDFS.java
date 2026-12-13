import java.util.*;

public class CloneGraphDFS {

    HashMap<Node, Node> visited = new HashMap<>();

    public Node cloneGraph(Node node) {

        if (node == null) {
            return null;
        }

        if (visited.containsKey(node)) {
            return visited.get(node);
        }

        Node clone = new Node();
        clone.val = node.val;
        clone.neighbors = new ArrayList<>();

        visited.put(node, clone);

        for (Node neighbor : node.neighbors) {
            clone.neighbors.add(cloneGraph(neighbor));
        }

        return clone;
    }
}