import java.util.*;

public class NetworkGraph {
    private final Map<Integer, List<Link>> adjacencyMap = new HashMap<>();

    public void addRouter(int routerId) {
        adjacencyMap.putIfAbsent(routerId, new ArrayList<>());
    }

    public void addLink(int source, int destination, int cost) {
        adjacencyMap.get(source).add(new Link(source, destination, cost));
        adjacencyMap.get(destination).add(new Link(destination, source, cost));
    }

    public Map<Integer, List<Link>> getAdjacencyMap() {
        return adjacencyMap;
    }

    public Set<Integer> getRouters() {
        return adjacencyMap.keySet();
    }
}