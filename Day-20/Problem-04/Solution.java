import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

class Solution {
    private record Edge(int to, int delay) {}
    private record Arrival(int node, int time) {}

    public int networkDelayTime(int[][] times, int n, int k) {
        List<List<Edge>> graph = new ArrayList<>();
        for (int node = 0; node <= n; node++) graph.add(new ArrayList<>());
        for (int[] edge : times) graph.get(edge[0]).add(new Edge(edge[1], edge[2]));
        int[] distance = new int[n + 1];
        Arrays.fill(distance, Integer.MAX_VALUE);
        distance[k] = 0;
        PriorityQueue<Arrival> heap = new PriorityQueue<>(Comparator.comparingInt(Arrival::time));
        heap.add(new Arrival(k, 0));
        while (!heap.isEmpty()) {
            Arrival current = heap.remove();
            if (current.time != distance[current.node]) continue;
            for (Edge edge : graph.get(current.node)) {
                int time = current.time + edge.delay;
                if (time >= distance[edge.to]) continue;
                distance[edge.to] = time;
                heap.add(new Arrival(edge.to, time));
            }
        }
        int last = 0;
        for (int node = 1; node <= n; node++) last = Math.max(last, distance[node]);
        return last == Integer.MAX_VALUE ? -1 : last;
    }
}
