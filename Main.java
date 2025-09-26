public class Main {
    public static void main(String[] args) {
        NetworkGraph network = new NetworkGraph();

        // Create Routers
        for (int i = 0; i < 6; i++) {
            network.addRouter(i);
        }

        // Add Links
        network.addLink(0, 1, 2);
        network.addLink(0, 2, 5);
        network.addLink(1, 2, 1);
        network.addLink(1, 3, 3);
        network.addLink(2, 4, 2);
        network.addLink(3, 4, 4);
        network.addLink(3, 5, 6);
        network.addLink(4, 5, 1);

        // Print Routing Table for Each Router
        for (int routerId : network.getRouters()) {
            OSPFAlgorithm.printRoutingTable(routerId, network.getAdjacencyMap());
        }
    }
}