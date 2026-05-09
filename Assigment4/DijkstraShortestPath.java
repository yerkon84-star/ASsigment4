package Assigment4;

import java.util.*;

public class DijkstraShortestPath {

    static class Edge {
        String destinationCity;
        int distance;

        Edge(String destinationCity, int distance) {
            this.destinationCity = destinationCity;
            this.distance = distance;
        }
    }

    private Map<String, List<Edge>> roadNetwork;

    public DijkstraShortestPath() {
        roadNetwork = new HashMap<>();

        roadNetwork.put("Edinburgh", new ArrayList<>());
        roadNetwork.put("Perth", new ArrayList<>());
        roadNetwork.put("Dundee", new ArrayList<>());

        addRoad("Edinburgh", "Perth", 5);
        addRoad("Perth", "Dundee", 4);
        addRoad("Edinburgh", "Dundee", 15);
    }

    public void addRoad(
            String sourceCity,
            String destinationCity,
            int distance
    ) {
        roadNetwork.get(sourceCity)
                .add(new Edge(destinationCity, distance));

        roadNetwork.get(destinationCity)
                .add(new Edge(sourceCity, distance));
    }

    public void findShortestPath(
            String sourceCity,
            String destinationCity
    ) {
        Map<String, Integer> shortestDistances = new HashMap<>();
        Map<String, String> previousCities = new HashMap<>();

        PriorityQueue<String> priorityQueue =
                new PriorityQueue<>(
                        Comparator.comparingInt(shortestDistances::get)
                );

        for (String city : roadNetwork.keySet()) {
            shortestDistances.put(city, Integer.MAX_VALUE);
        }

        shortestDistances.put(sourceCity, 0);

        priorityQueue.add(sourceCity);

        while (!priorityQueue.isEmpty()) {
            String currentCity = priorityQueue.poll();

            List<Edge> neighboringRoads =
                    roadNetwork.get(currentCity);

            for (Edge road : neighboringRoads) {
                int updatedDistance =
                        shortestDistances.get(currentCity)
                                + road.distance;

                if (updatedDistance
                        < shortestDistances.get(road.destinationCity)) {

                    shortestDistances.put(
                            road.destinationCity,
                            updatedDistance
                    );

                    previousCities.put(
                            road.destinationCity,
                            currentCity
                    );

                    priorityQueue.add(road.destinationCity);
                }
            }
        }

        List<String> shortestPath = new ArrayList<>();

        String currentCity = destinationCity;

        while (currentCity != null) {
            shortestPath.add(currentCity);
            currentCity = previousCities.get(currentCity);
        }

        Collections.reverse(shortestPath);

        System.out.println("Shortest Path:");
        for (String city : shortestPath) {
            System.out.print(city + " ");
        }

        System.out.println();

        System.out.println(
                "Total Distance: "
                        + shortestDistances.get(destinationCity)
        );
    }

    public static void main(String[] args) {
        DijkstraShortestPath shortestPathFinder =
                new DijkstraShortestPath();

        shortestPathFinder.findShortestPath(
                "Edinburgh",
                "Dundee"
        );
    }
}