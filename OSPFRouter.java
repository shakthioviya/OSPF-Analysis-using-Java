import java.util.*;

class OSPFRouter {
    static class Edge {
        int destination;
        int cost;

        Edge(int destination, int cost) {
            this.destination = destination;
            this.cost = cost;
        }
    }

    static class Node implements Comparable<Node> {
        int id;
        int cost;

        Node(int id, int cost) {
            this.id = id;
            this.cost = cost;
        }

        public int compareTo(Node other) {
            return Integer.compare(this.cost, other.cost);
        }
    }

    static void ospf(int start, List<Edge>[] graph) {
        int n = graph.length;
        int[] distance = new int[n];
        int[] previous = new int[n];

        Arrays.fill(distance, Integer.MAX_VALUE);
        Arrays.fill(previous, -1);
        distance[start] = 0;

        PriorityQueue<Node> pq = new PriorityQueue<>();
        pq.offer(new Node(start, 0));

        while (!pq.isEmpty()) {
            Node current = pq.poll();
            int u = current.id;

            for (Edge edge : graph[u]) {
                int v = edge.destination;
                int weight = edge.cost;

                if (distance[v] > distance[u] + weight) {
                    distance[v] = distance[u] + weight;
                    previous[v] = u;
                    pq.offer(new Node(v, distance[v]));
                }
            }
        }

        // Print shortest paths
        System.out.println("Shortest paths from Router " + start + ":");
        for (int i = 0; i < n; i++) {
            System.out.print("To Router " + i + " - Cost: " + distance[i] + " - Path: ");
            printPath(previous, i);
            System.out.println();
        }
    }

    static void printPath(int[] prev, int target) {
        if (prev[target] != -1) {
            printPath(prev, prev[target]);
        }
        System.out.print(target + " ");
    }

    public static void main(String[] args) {
        int numRouters = 5;
        List<Edge>[] graph = new ArrayList[numRouters];

        for (int i = 0; i < numRouters; i++) {
            graph[i] = new ArrayList<>();
        }

        // Define OSPF links (bidirectional with cost)
        graph[0].add(new Edge(1, 2));
        graph[0].add(new Edge(2, 4));
        graph[1].add(new Edge(0, 2));
        graph[1].add(new Edge(2, 1));
        graph[1].add(new Edge(3, 7));
        graph[2].add(new Edge(0, 4));
        graph[2].add(new Edge(1, 1));
        graph[2].add(new Edge(3, 3));
        graph[3].add(new Edge(1, 7));
        graph[3].add(new Edge(2, 3));
        graph[3].add(new Edge(4, 1));
        graph[4].add(new Edge(3, 1));

        ospf(0, graph); // Start from router 0
    }
}