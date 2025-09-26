import java.util.*;

public class OSPFAlgorithm {

    public static Map<Integer, Integer> dijkstra(Map<Integer, List<Link>> graph, int start) {
        Map<Integer, Integer> distances = new HashMap<>();
        Map<Integer, Integer> previous = new HashMap<>();
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[1]));

        for (Integer router : graph.keySet()) {
            distances.put(router, Integer.MAX_VALUE);
        }
        distances.put(start, 0);
        pq.offer(new int[]{start, 0});

        while (!pq.isEmpty()) {
            int[] current = pq.poll();
            int u = current[0];

            for (Link link : graph.get(u)) {
                int v = link.getDestination();
                int cost = link.getCost();

                if (distances.get(v) > distances.get(u) + cost) {
                    distances.put(v, distances.get(u) + cost);
                    previous.put(v, u);
                    pq.offer(new int[]{v, distances.get(v)});
                }
            }
        }

        return distances;
    }

    public static void printRoutingTable(int routerId, Map<Integer, List<Link>> graph) {
        Map<Integer, Integer> distances = dijkstra(graph, routerId);
        System.out.println("\nRouting Table for Router " + routerId);
        System.out.println("Destination\tCost");
        for (Map.Entry<Integer, Integer> entry : distances.entrySet()) {
            System.out.println("    " + entry.getKey() + "\t\t" + entry.getValue());
        }
    }
}