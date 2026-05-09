package Assigment4;

import java.util.*;

public class GraphTraversal {

    private Map<String, List<String>> adjacencyList;

    public GraphTraversal() {
        adjacencyList = new HashMap<>();

        adjacencyList.put("A", Arrays.asList("C", "B", "D"));
        adjacencyList.put("B", Arrays.asList("A", "C", "E", "G"));
        adjacencyList.put("C", Arrays.asList("A", "B", "D"));
        adjacencyList.put("D", Arrays.asList("C", "A"));
        adjacencyList.put("E", Arrays.asList("G", "F", "B"));
        adjacencyList.put("F", Arrays.asList("G", "E"));
        adjacencyList.put("G", Arrays.asList("F", "B"));
    }

    public void performDepthFirstSearch(String sourceVertex) {
        Set<String> visitedVertices = new HashSet<>();

        System.out.println("DFS Traversal:");
        depthFirstSearchRecursive(sourceVertex, visitedVertices);

        System.out.println();
    }

    private void depthFirstSearchRecursive(
            String currentVertex,
            Set<String> visitedVertices
    ) {
        visitedVertices.add(currentVertex);

        System.out.print(currentVertex + " ");

        List<String> neighbors = adjacencyList.get(currentVertex);

        for (String neighbor : neighbors) {
            if (!visitedVertices.contains(neighbor)) {
                depthFirstSearchRecursive(neighbor, visitedVertices);
            }
        }
    }

    public void performBreadthFirstSearch(String sourceVertex) {
        Set<String> visitedVertices = new HashSet<>();
        Queue<String> vertexQueue = new LinkedList<>();

        visitedVertices.add(sourceVertex);
        vertexQueue.add(sourceVertex);

        System.out.println("BFS Traversal:");

        while (!vertexQueue.isEmpty()) {
            String currentVertex = vertexQueue.poll();

            System.out.print(currentVertex + " ");

            List<String> neighbors = adjacencyList.get(currentVertex);

            for (String neighbor : neighbors) {
                if (!visitedVertices.contains(neighbor)) {
                    visitedVertices.add(neighbor);
                    vertexQueue.add(neighbor);
                }
            }
        }

        System.out.println();
    }

    public static void main(String[] args) {
        GraphTraversal graphTraversal = new GraphTraversal();

        graphTraversal.performDepthFirstSearch("A");
        graphTraversal.performBreadthFirstSearch("A");
    }
}