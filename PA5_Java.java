import java.util.ArrayList;
import java.util.Random;
import java.util.Arrays;

public class PA5_Java {
   public static class CircuitNode {
      public ArrayList<Integer> children = new ArrayList<Integer>();
      public ArrayList<Float> distances = new ArrayList<Float>();
   }

   public static ArrayList<CircuitNode> create_circuit(int num_vertices, int s) {
      ArrayList<CircuitNode> circuit = new ArrayList<CircuitNode>(num_vertices);
   
      // Create a complete undirected graph with random positive edge weights
      float[][] graph = new float[num_vertices][num_vertices];
      Random rand = new Random();
      for (int i = 0; i < num_vertices; i++) {
         for (int j = i+1; j < num_vertices; j++) {
            float weight = rand.nextFloat() * 10 + 1; // Random weight between 1 and 10
            graph[i][j] = weight;
            graph[j][i] = weight;
         }
      }
   
      // Randomly generate Hamiltonian Circuits and store the best solution found so far
      float bestCost = Float.POSITIVE_INFINITY;
      ArrayList<CircuitNode> bestCircuit = null;
      for (int i = 0; i < s; i++) {
         int[] randomCircuit = generateRandomCircuit(num_vertices);
         float cost = calculateCost(randomCircuit, graph);
         if (cost < bestCost) {
            bestCost = cost;
            bestCircuit = convertToCircuit(randomCircuit, graph);
         }
      }
   
      // Output the best solution found along with its total edge weight
      System.out.print("Best circuit found: ");
      for (CircuitNode node : bestCircuit) {
         System.out.print(bestCircuit.indexOf(node) + " -> ");
         for (int i = 0; i < node.children.size(); i++) {
            System.out.print(node.children.get(i) + " ");
         }
      }
      System.out.println(bestCircuit.get(0).children.get(0));
      float totalCost = 0;
      for (CircuitNode node : bestCircuit) {
         for (int i = 0; i < node.children.size(); i++) {
            totalCost += node.distances.get(i);
         }
      }
      System.out.println("Total edge weight: " + totalCost);
   
      return bestCircuit;
   }

   private static int[] generateRandomCircuit(int num_vertices) {
      int[] circuit = new int[num_vertices];
      for (int i = 0; i < num_vertices; i++) {
         circuit[i] = i;
      }
      Random rand = new Random();
      for (int i = num_vertices - 1; i > 0; i--) {
         int j = rand.nextInt(i + 1);
         int temp = circuit[i];
         circuit[i] = circuit[j];
         circuit[j] = temp;
      }
   
    // Check if the circuit visits every node
      boolean[] visited = new boolean[num_vertices];
      Arrays.fill(visited, false);
      visited[circuit[0]] = true;
      visited[circuit[circuit.length - 1]] = true;
      for (int i = 1; i < circuit.length - 1; i++) {
         if (visited[circuit[i]]) {
            // Node has already been visited
            return generateRandomCircuit(num_vertices);
         }
         visited[circuit[i]] = true;
      }
   
      return circuit;
   }   
   private static float calculateCost(int[] circuit, float[][] graph) {
      float cost = 0;
      for (int i = 0; i < circuit.length - 1; i++) {
         cost += graph[circuit[i]][circuit[i+1]];
      }
      cost += graph[circuit[circuit.length-1]][circuit[0]]; // Add the last edge
      return cost;
   }

   private static ArrayList<CircuitNode> convertToCircuit(int[] circuit, float[][] graph) {
      ArrayList<CircuitNode> result = new ArrayList<CircuitNode>(circuit.length);
      for (int i = 0; i < circuit.length; i++) {
         CircuitNode node = new CircuitNode();
         node.children.add(circuit[(i+1) % circuit.length]);
         node.distances.add(graph[circuit[i]][circuit[(i+1) % circuit.length]]);
         result.add(node);
      }
      return result;
   }

   public static void main(String[] args) {
      int num_vertices = 5;
      int s = 10;
      ArrayList<CircuitNode> prob = PA5_Java.create_circuit(num_vertices, s);
   }
}

