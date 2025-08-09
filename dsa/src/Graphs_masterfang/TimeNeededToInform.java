package Graphs_masterfang;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Queue;

public class TimeNeededToInform {
	int[] informTime;
	HashMap<Integer, List<Integer>> graph;
	boolean[] seen;

	public int numOfMinutes(int n, int headID, int[] manager, int[] informTime) {
		this.informTime = informTime;
		graph = createAdjacencyList(manager);
		this.seen = new boolean[n];
		int numMins = dfs(graph, headID, 0);

//		Queue<Integer> queue = new LinkedList<Integer>();
//		int numMins = bfs(queue, graph, headID, 0);
		System.out.println("numMins :" + numMins);
		return numMins;

	}

	public int bfs(Queue<Integer> queue, HashMap<Integer, List<Integer>> graph, int id, int qLen) {
		List<Integer> subordinates = graph.get(id);
		if (subordinates == null) {
			return informTime[id];
		}
		for (Integer vertex : subordinates) {
			queue.add(vertex);
			qLen++;
		}
		int maxTime = informTime[id];
		int temp = 0;
		while (!queue.isEmpty()) {
			if (qLen == 0) {
				qLen = queue.size();
				maxTime = maxTime + temp;
				temp = 0;
			}
			Integer empId = queue.poll();
			int time = informTime[empId];
			if (time > temp)
				temp = time;
			List<Integer> subordinateList = graph.get(empId);
			if (subordinateList != null)
				for (Integer vertex : subordinateList) {
					queue.add(vertex);
				}
			qLen--;
		}
		return maxTime;
	}

//	public int dfs(HashMap<Integer, List<Integer>> graph, int id, int numMins) {
//
//		if (graph.get(id) == null) {
//			return 0;
//		}
//		int max = 0;
//		List<Integer> subordinates = graph.get(id);
//		for (Integer vertex : subordinates) {
//			max = Math.max(max, dfs(graph, vertex, max));
////			if (graph.get(vertex) == null) {
////				int temp = numMins + informTime[vertex];
////				this.seen[vertex] = true;
////				if (temp > numMins) {
////					numMins = temp;
////				}
//		}
////		}
//		return max + informTime[id];
//	}
	public int dfs(HashMap<Integer, List<Integer>> graph, int id, int numMins) {
		List<Integer> subordinates = graph.get(id);

		if (subordinates == null) {
			return 0;
		}
		numMins = 0;
		for (Integer vertex : subordinates) {
			int temp = dfs(graph, vertex, numMins);
			if (temp > numMins) {
				numMins = temp;
			}
		}
		return numMins + informTime[id];
	}

	public HashMap<Integer, List<Integer>> createAdjacencyList(int[] manager) {

		HashMap<Integer, List<Integer>> graph = new HashMap<Integer, List<Integer>>();
		for (int empId = 0; empId < manager.length; empId++) {
			if (manager[empId] == -1)
				continue;
			if (graph.containsKey(manager[empId])) {
				List<Integer> subordinates = graph.get(manager[empId]);
				subordinates.add(empId);
				graph.put(manager[empId], subordinates);
			} else {
				List<Integer> subordinates = new ArrayList<Integer>();
				subordinates.add(empId);
				graph.put(manager[empId], subordinates);
			}
		}
		return graph;
	}
}
