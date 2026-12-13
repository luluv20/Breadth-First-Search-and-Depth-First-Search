import java.util.*;

public class CloneGraphBFS {

    public Node cloneGraph(Node node) {

        if (node == null) {
            return null;
        }

        HashMap<Node, Node> visited = new HashMap<>();
        Queue<Node> queue = new LinkedList<>();

        Node clone = new Node();
        clone.val = node.val;
        clone.neighbors = new ArrayList<>();

        visited.put(node, clone);
        queue.add(node);

        while (!queue.isEmpty()) {

            Node current = queue.remove();

            for (Node neighbor : current.neighbors) {

                if (!visited.containsKey(neighbor)) {

                    Node neighborClone = new Node();
                    neighborClone.val = neighbor.val;
                    neighborClone.neighbors = new ArrayList<>();

                    visited.put(neighbor, neighborClone);
                    queue.add(neighbor);
                }

                visited.get(current).neighbors.add(visited.get(neighbor));
            }
        }

        return clone;
    }
}