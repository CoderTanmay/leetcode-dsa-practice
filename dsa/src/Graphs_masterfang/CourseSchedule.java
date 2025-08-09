package Graphs_masterfang;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.Queue;
import java.util.Stack;

public class CourseSchedule {
//	https://leetcode.com/problems/course-schedule/.
	HashMap<Integer, List<Integer>> graph = new HashMap<Integer, List<Integer>>();
	boolean[] visited;
	boolean[] completedCourses;
	Integer indegree[];

	public boolean canFinish(int numCourses, int[][] prerequisites) {
		// topological sort
		indegree = new Integer[numCourses];
		Arrays.fill(indegree, 0);
		boolean flag;
		createAjacencyList(numCourses, prerequisites);
		if (graph == null)
			return false;

//		return bfs(numCourses);
		return topologicalSort(numCourses);
//		return topologicalSortRecursive(numCourses);
	}

	boolean bfs(int numCourses, int[][] prerequisites) {
		visited = new boolean[numCourses];
		completedCourses = new boolean[numCourses];
		boolean flag = true;
		for (int i = 0; i < numCourses && flag; i++) {
			flag = bfs(i);
		}
		System.out.println(flag);
		return flag;
	}

	boolean topologicalSort(int numCourses) {
		return topologicalSort_isGraphAcyclic(numCourses);
	}

	boolean topologicalSortRecursive(int numCourses) {
		return topologicalSort_isGraphAcyclic_recursive();
	}

	// Gets into infinite loop for few use cases
	boolean bfs(int courseId) {
		Queue<Integer> queue = new LinkedList<Integer>();
		visited[courseId] = true;

		List<Integer> dependents = graph.get(courseId);
		if (dependents != null)
			dependents.forEach(i -> queue.add(i));
		while (!queue.isEmpty()) {
			Integer currCourse = queue.poll();
			if (visited[currCourse])
				return false;
			visited[currCourse] = true;
			List<Integer> list = graph.get(currCourse);
			if (list != null)
				list.stream().forEach(i -> queue.add(i));

		}
		return true;

	}

	boolean topologicalSort_isGraphAcyclic_recursive() {
		// Basically it takes a vertex with indegree zero
		// Goes for its directed edges and substracts their indegree's by 1
		int index = -1;
		for (int i = 0; i < indegree.length; i++) {
			if (indegree[i] == 0) {
				index = i;
			}
		}
		if (index > -1) {
			int courseId = index;
			indegree[courseId]--;
			List<Integer> dependentCourses = graph.get(courseId);
			if (dependentCourses != null)
				dependentCourses.forEach(i -> indegree[i]--);
			return topologicalSort_isGraphAcyclic_recursive();
		} else {
			return Arrays.asList(indegree).stream().allMatch(i -> i == -1);
		}
	}

	boolean topologicalSort_isGraphAcyclic(int numCourses) {
		// Basically it takes a vertex with indegree zero
		// Goes for its directed edges and substracts their indegree's by 1
		Stack<Integer> stack = new Stack<>();
		int countOfVisited = 0;
		for (int i = 0; i < indegree.length; i++) {
			if (indegree[i] == 0) {
				stack.add(i);
			}
		}
		while (stack.size() > 0) {
			int courseId = stack.pop();
			indegree[courseId]--;
			countOfVisited++;
			List<Integer> dependentCourses = graph.get(courseId);
			if (dependentCourses != null) {
				dependentCourses.forEach(i -> {
					indegree[i]--;
					if (indegree[i] == 0) {
						stack.push(i);
					}
				});
			}
		}
		return countOfVisited == numCourses;
	}

	void createAjacencyList(int numCourses, int[][] prerequisites) {
		int rowMax = prerequisites.length;
		for (int i = 0; i < rowMax; i++) {
			if (prerequisites[i][1] == prerequisites[i][0]) {
				graph = null;
				break;
			}
			if (graph.containsKey(prerequisites[i][1])) {
				List<Integer> prereqOf = graph.get(prerequisites[i][1]);
				prereqOf.add(prerequisites[i][0]);
				graph.put(prerequisites[i][1], prereqOf);
			} else {
				List<Integer> prereqOf = new ArrayList<Integer>();
				prereqOf.add(prerequisites[i][0]);
				graph.put(prerequisites[i][1], prereqOf);
			}
			indegree[prerequisites[i][0]]++;
		}

	}
}
