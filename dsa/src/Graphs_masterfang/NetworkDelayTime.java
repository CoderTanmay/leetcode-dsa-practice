package Graphs_masterfang;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.PriorityQueue;

//https://leetcode.com/problems/network-delay-time/

public class NetworkDelayTime {
	HashMap<Integer, ArrayList<ArrayList<Integer>>> adjList = new HashMap<>();
	Integer[] distanceArr;
	PriorityQueue<Integer> minHeap;

	public int networkDelayTime(int[][] times, int n, int k) {
		distanceArr = new Integer[n + 1];
		Arrays.fill(distanceArr, Integer.MAX_VALUE);
		// Setting the distance of k node as 0
		// We have node values > 0. we basically store node 1's distance in Arr at index
		// 1.
		// So arr at index 0 is always going to be Infinity. we reset it after our
		// iteration.
		distanceArr[k] = 0;

//		djikstraAlgo_shortestTimeToReachAllFromK(times, n, k);
//		bellManFordAlgo_shortestPathFromK(times, n, k);

		distanceArr[0] = 0;
		Integer result = Arrays.asList(distanceArr).stream().max(Integer::compare).get();
		if (result == Integer.MAX_VALUE)
			return -1;
		// Presence of max value indicates theres some node which has not been reached.
		return result;

	}
	// Djikstra's algo
	// Valid only on weight directed graph.
	// Useful when Q is to find Min Max.
	// Uses Greedy algorithm. whats Greedy Algo?
	// It is a concept wherein , if we want to reach somewhere quickly,
	// and there are two paths , we chose the smallest one. Thats it. Very simple !

	// Constraints for Djikstra's algo
	// It cannot handle negative weights.
	void djikstraAlgo_shortestTimeToReachAllFromK(int[][] times, int n, int k) {
		minHeap = new PriorityQueue<Integer>((a, b) -> Integer.compare(distanceArr[a], distanceArr[b]));

//		minHeap = new PriorityQueue<Integer>((a, b) -> distanceArr[a] < distanceArr[b] ? 1 : -1);

		createAdjList(times, n, k);

		// minHeap var is basically going to stores all nodes who are yet to traverse
		// from.
		// we set value of k ,indicating we can start traversing from k
		minHeap.add(k);
		while (!minHeap.isEmpty()) {
			int shortestTimeVertex = minHeap.poll();
			// Iterates the vertex and gets the edge with minimum weight
			ArrayList<ArrayList<Integer>> list = this.adjList.get(shortestTimeVertex);
			if (list != null) {
				for (int i = 0; i < list.size(); i++) {
					int target = list.get(i).get(0);
					int weight = list.get(i).get(1);
					int timeToReach;
					if (distanceArr[shortestTimeVertex] != Integer.MAX_VALUE)
						timeToReach = weight + distanceArr[shortestTimeVertex];
					else
						timeToReach = weight;
					if (timeToReach < distanceArr[target]) {
						distanceArr[target] = timeToReach;
						minHeap.add(target);
					}
				}
			}
		}
	}

	void createAdjList(int[][] times, int n, int k) {
		for (int i = 0; i < times.length; i++) {
			int source = times[i][0];
			int target = times[i][1];
			int weight = times[i][2];

			ArrayList<Integer> list = new ArrayList<>();
			ArrayList<ArrayList<Integer>> finalList = new ArrayList<>();
			list.add(target);
			list.add(weight);
			finalList.add(list);

			ArrayList<ArrayList<Integer>> existingList = this.adjList.get(source);
			if (existingList != null)
				finalList.addAll(existingList);
			this.adjList.put(source, finalList);
		}
	}

	// Bellman ford algorithm overcomes the constraint of djikstra
	// It can handle negative weights as well.
	// Only constraint is, graph should not have negative cycle(a cycle where sum of
	// all paths/edges is negative).
	// Djikstra algo is usually faster.
	// Bellman ford uses the principal of DP.
	// The algorithm has n-1 iterations,and every iteration usually would update
	// best path for that node.
	// If there are no updates,we can stop and return indicating completion
	// If the iteration go beyond n-1 and there are still updates to the nodes best
	// path value,it indicates negative cycle.
//	You already found the shortest paths with V - 1 relaxations.
//
//	Now, if an edge (u → v) can still be relaxed:
//	if (distance[u] + weight < distance[v])
//	then there exists a path from source to v that keeps getting shorter, even after accounting for all possible paths.
//
//	This is only possible if there's a cycle that can decrease the total cost — i.e., a negative weight cycle.
	void bellManFordAlgo_shortestPathFromK(int[][] times, int n, int k) {
		// We iterate n-1 times
		for (int i = 0; i < n - 1; i++) {
			boolean distancesUpdated = false;
			for (int j = 0; j < times.length; j++) {
				int source = times[j][0];
				int target = times[j][1];
				int weight = times[j][2];

				if (distanceArr[source] != Integer.MAX_VALUE && distanceArr[target] > distanceArr[source] + weight) {
					distanceArr[target] = distanceArr[source] + weight;
					distancesUpdated = true;
				}
			}
			if (!distancesUpdated)
				break;
		}
	}
}
