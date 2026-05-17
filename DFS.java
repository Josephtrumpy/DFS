import java.util.*;
import java.io.*;

public class DFSAssignment {

    public static void main(String[] args) {
        String filename = "graph.txt";

        try {
            BufferedReader br = new BufferedReader(new FileReader(filename));

            int n = Integer.parseInt(br.readLine().trim());
            List<List<Integer>> graph = new ArrayList<>();

            for (int lcv = 0; lcv < n; lcv++) {
                graph.add(new ArrayList<Integer>());
            }

            String line;

            while ((line = br.readLine()) != null) {
                String[] parts = line.split(" ");
                int u = Integer.parseInt(parts[0]);
                int v = Integer.parseInt(parts[1]);

                graph.get(u).add(v);
                graph.get(v).add(u);
            }

            br.close();

            System.out.println("Adjacency List:");
            for (int lcv = 0; lcv < n; lcv++) {
                System.out.println(lcv + ": " + graph.get(lcv));
            }

            List<Integer> dfsOrder = dfs(graph, 0);

            System.out.println("DFS starting from node 0: " + dfsOrder);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static List<Integer> dfs(List<List<Integer>> graph, int start) {
        boolean[] visited = new boolean[graph.size()];
        Stack<Integer> stack = new Stack<>();
        List<Integer> order = new ArrayList<>();

        stack.push(start);

        while (!stack.isEmpty()) {
            int node = stack.pop();

            if (!visited[node]) {
                visited[node] = true;
                order.add(node);

                List<Integer> neighbors = graph.get(node);

                for (int lcv = neighbors.size() - 1; lcv >= 0; lcv--) {
                    int next = neighbors.get(lcv);

                    if (!visited[next]) {
                        stack.push(next);
                    }
                }
            }
        }

        return order;
    }
}
