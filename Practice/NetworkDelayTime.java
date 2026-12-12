package Practice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

/**
 * LeetCode 743: Network Delay Time
 * Difficulty: Medium
 * 
 * You are given a network of n nodes, labeled from 1 to n. You are also given times, 
 * a list of travel times as directed edges times[i] = (u_i, v_i, w_i), where u_i is 
 * the source node, v_i is the target node, and w_i is the time it takes for a signal 
 * to travel from source to target.
 * 
 * We will send a signal from a given node k. Return the minimum time it takes for 
 * all the n nodes to receive the signal. If it is impossible for all the n nodes 
 * to receive the signal, return -1.
 * 
 * Approach:
 * - Dijkstra's Shortest Path Algorithm (Directed Weighted Graph with Min-Heap).
 * - Build a directed weighted adjacency list for nodes 1..n.
 * - Maintain a distance array dist[1..n] initialized to infinity, with dist[k] = 0.
 * - Use a Min-Heap ordered by cumulative travel time to greedily process the closest 
 *   unsettled node next, skipping stale heap entries where time > dist[node].
 * - After shortest paths from k are computed, the network delay time is the maximum 
 *   shortest distance across all nodes 1..n (or -1 if any node remains unreachable).
 * 
 * Complexity:
 * - Time: O((V + E) log V), where V = n nodes and E = times.length edges.
 * - Space: O(V + E) for the adjacency list, distance array, and priority queue.
 */
public class NetworkDelayTime {

    public int networkDelayTime(int[][] times, int n, int k) {
        if (n <= 0 || k < 1 || k > n) {
            return -1;
        }

        List<List<int[]>> graph = new ArrayList<>(n + 1);
        for (int i = 0; i <= n; i++) {
            graph.add(new ArrayList<>());
        }

        if (times != null) {
            for (int[] edge : times) {
                graph.get(edge[0]).add(new int[]{edge[1], edge[2]});
            }
        }

        int[] dist = new int[n + 1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[k] = 0;

        // Min-heap stores {node, distanceFromSource}
        PriorityQueue<int[]> minHeap = new PriorityQueue<>(Comparator.comparingInt(a -> a[1]));
        minHeap.offer(new int[]{k, 0});

        while (!minHeap.isEmpty()) {
            int[] current = minHeap.poll();
            int u = current[0];
            int currentDist = current[1];

            // Skip outdated entries already superseded by a shorter path
            if (currentDist > dist[u]) {
                continue;
            }

            for (int[] edge : graph.get(u)) {
                int v = edge[0];
                int weight = edge[1];
                int nextDist = currentDist + weight;

                if (nextDist < dist[v]) {
                    dist[v] = nextDist;
                    minHeap.offer(new int[]{v, nextDist});
                }
            }
        }

        int maxDelay = 0;
        for (int i = 1; i <= n; i++) {
            if (dist[i] == Integer.MAX_VALUE) {
                return -1; // Node i is unreachable from k
            }
            maxDelay = Math.max(maxDelay, dist[i]);
        }

        return maxDelay;
    }

    public static void main(String[] args) {
        NetworkDelayTime solution = new NetworkDelayTime();

        // Test 1: Standard graph -> max shortest path is 2 (2 -> 3 -> 4)
        int[][] times1 = {{2, 1, 1}, {2, 3, 1}, {3, 4, 1}};
        System.out.println("Test 1 (n=4, k=2): " + solution.networkDelayTime(times1, 4, 2)); // Expected: 2

        // Test 2: Simple directed edge 1 -> 2
        int[][] times2 = {{1, 2, 1}};
        System.out.println("Test 2 (n=2, k=1): " + solution.networkDelayTime(times2, 2, 1)); // Expected: 1

        // Test 3: Node 1 unreachable when starting from k = 2
        int[][] times3 = {{1, 2, 1}};
        System.out.println("Test 3 (n=2, k=2): " + solution.networkDelayTime(times3, 2, 2)); // Expected: -1

        // Test 4: Cycle and relaxation (1->2->3 costs 3 < direct 1->3 cost 4)
        int[][] times4 = {{1, 2, 1}, {2, 3, 2}, {1, 3, 4}, {3, 1, 1}};
        System.out.println("Test 4 (n=3, k=1): " + solution.networkDelayTime(times4, 3, 1)); // Expected: 3

        // Test 5: Single node network
        int[][] times5 = {};
        System.out.println("Test 5 (n=1, k=1): " + solution.networkDelayTime(times5, 1, 1)); // Expected: 0
    }
}
