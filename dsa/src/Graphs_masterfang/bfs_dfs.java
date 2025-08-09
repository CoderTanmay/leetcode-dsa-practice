package Graphs_masterfang;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class bfs_dfs {

//	graph
//	0->1,3
//	1-> 0
//	3->0,4,5,2
//	4->6
//	5->3
//	2->3,8
//	6->7
//	7->6

	HashMap<Integer, List<Integer>> graphObj = new HashMap<Integer, List<Integer>>();
	List<Integer> result = new ArrayList<Integer>();
	boolean[] seen = new boolean[25];

	public void bfs() {
		createAdjacencyList();
		Queue<Integer> queue = new LinkedList<>();
		queue.add(0);
		LinkedHashSet<Integer> result = new LinkedHashSet<Integer>();

		while (!queue.isEmpty()) {
			Integer val = queue.poll();
			result.add(val);
			seen[val] = true;
			List<Integer> values = graphObj.get(val);
			if (values != null) {
				values.forEach(i -> {
					if (!seen[i])
						queue.add(i);
				});
			}
		}
		result.forEach(i -> System.out.print(i + ","));
	}

	public void dfsCaller() {
		createAdjacencyList();
		dfs(0);
		result.forEach(i -> System.out.println(i));
	}

	public void dfs(int vertex) {
		if (seen[vertex]) {
			return;
		} else {
			result.add(vertex);
			seen[vertex] = true;
		}
		List<Integer> values = graphObj.get(vertex);
		if (values != null)
			values.forEach(val -> {
				dfs(val);
			});

	}

	public void createAdjacencyList() {
		graphObj.put(0, Arrays.asList(1, 3));
		graphObj.put(1, Arrays.asList(0));
		graphObj.put(3, Arrays.asList(0, 4, 5, 2));
		graphObj.put(4, Arrays.asList(6));
		graphObj.put(5, Arrays.asList(3));
		graphObj.put(2, Arrays.asList(3, 8));
		graphObj.put(6, Arrays.asList(7));
		graphObj.put(7, Arrays.asList(6));

	}
}
