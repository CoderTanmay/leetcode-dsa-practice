package BinaryTrees;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class BFSProbs {

//1.	Given the root of a binary tree, 
//	return the level order traversal of its nodes' values. 
//			(i.e., from left to right, level by level).

	List<List<Integer>> resultList = new ArrayList<>();

	public void bfsCaller(TreeNode root) {
		bfsTraversal(root);
		int i = 0;
		for (List<Integer> list : resultList) {
			System.out.print("Level " + i + " values are : ");
			for (Integer num : list) {
				System.out.print(num + ",");
			}
			System.out.println();
			i++;
		}
	}

	public void bfsTraversal(TreeNode root) {

		Queue<TreeNode> queue = new LinkedList<>();
		queue.add(root);
		int qlen = queue.size();
		List<Integer> list = new ArrayList<>();

		while (!queue.isEmpty()) {
			TreeNode curNode = queue.poll();
			list.add(curNode.val);
			if (curNode.left != null) {
				queue.add(curNode.left);
			}
			if (curNode.right != null) {
				queue.add(curNode.right);
			}
			qlen--;
			if (qlen == 0) {
				// New level starts from next loop
				resultList.add(list);
				list = new ArrayList<>();
				qlen = queue.size();
			}
		}
	}
//2.	Given the root of a binary tree, return the average value of the nodes on each level 
//			in the form of an array.
//			Answers within 10-5 of the actual answer will be accepted.
//	Input: root = [3,9,20,15,7]
//			Output: [3.00000,14.50000,11.00000]

	public void bfsAvgValAtEachLevel(TreeNode root) {
		List<Double> resultList = new ArrayList<>();

		Queue<TreeNode> queue = new LinkedList<>();
		queue.add(root);
		int qlen = queue.size();
		int levelNodesCount = queue.size();
		double sum = 0.0;
		while (!queue.isEmpty()) {
			TreeNode curNode = queue.poll();
			sum = sum + curNode.val;
			if (curNode.left != null) {
				queue.add(curNode.left);
			}
			if (curNode.right != null) {
				queue.add(curNode.right);
			}
			qlen--;
			if (qlen == 0) {
				// New level starts from next loop

				resultList.add((double) sum / levelNodesCount);
				sum = 0.0;
				qlen = queue.size();
				levelNodesCount = qlen;
			}
		}
		resultList.forEach(i -> System.out.println(i));
	}

//    3. Given a binary tree
//	class Node {
//		int val;
//		Node left;
//		Node right;
//		Node next;
//	}

//Populate each next pointer to point to its next right node. If there is no next right node,
//the next pointer should be set to NULL. Initially, all next pointers are set to NULL.
	public TreeNode connect(TreeNode root) {
		if (root == null)
			return null;
		bfs(root);
		return root;
	}

	public void bfs(TreeNode root) {

		Queue<TreeNode> queue = new LinkedList<>();
		queue.add(root);

		int qlen = queue.size();
		while (!queue.isEmpty()) {
			TreeNode cur = queue.poll();
			qlen--;
			if (qlen > 0 && queue.peek() != null)
				cur.next = queue.peek();

			if (cur.left != null)
				queue.add(cur.left);
			if (cur.right != null)
				queue.add(cur.right);

			if (qlen == 0) {
				qlen = queue.size();
			}

		}
	}

//4.	Given the root of a binary tree, return the zigzag level order traversal of its nodes' values. 
//			(i.e., from left to right, then right to left for the next level and alternate between).
//	Output:  zigzag order traversal will be 1 3 2 7 6 5 4.

	public void bfsTraversalZigZag(TreeNode root) {

		Queue<TreeNode> queue = new LinkedList<>();
		queue.add(root);
		int qlen = queue.size();
		List<Integer> list = new ArrayList<>();
		int level = 1;
		while (!queue.isEmpty()) {
			TreeNode curNode = queue.poll();
			list.add(curNode.val);
			if (curNode.left != null) {
				queue.add(curNode.left);
			}
			if (curNode.right != null) {
				queue.add(curNode.right);
			}
			qlen--;
			if (qlen == 0) {
				// New level starts from next loop
				if (level % 2 == 0) {
					Collections.reverse(list);
				}
				resultList.add(list);
				list = new ArrayList<>();
				qlen = queue.size();
				level++;
			}
		}
		resultList.stream().flatMap(List::stream).forEach(k -> System.out.print(k + " "));

	}

//	Print the left view of a tree.
	public void printLeftView(TreeNode root) {

		Queue<TreeNode> queue = new LinkedList<>();
		queue.add(root);
		int qlen = queue.size();
		TreeNode leftMostNode = null;
		while (!queue.isEmpty()) {
			TreeNode curNode = queue.poll();
			if (leftMostNode == null)
				leftMostNode = curNode;
			if (curNode.left != null) {
				queue.add(curNode.left);
			}
			if (curNode.right != null) {
				queue.add(curNode.right);
			}
			qlen--;
			if (qlen == 0) {
				// New level starts from next loop
				System.out.println(leftMostNode.val + " ");
				leftMostNode = null;
				qlen = queue.size();
			}
		}
	}

//	Given a Binary tree and a key in the binary tree, find the node right to the given key. 
//	If there is no node on right side, then return NULL. Expected time complexity is O(n)
//			where n is the number of nodes in the given binary tree.
	class Node {
		int data;
		Node left, right;

		public Node(int item) {
			data = item;
			left = right = null;
		}
	}

	Node nextRight(Node first, int k) {
		// Base Case
		if (first == null)
			return null;

		// Create an empty queue for level order traversal
		Queue<Node> q = new LinkedList<>();

		// Enqueue Root
		q.add(first);

		// A standard BFS loop
		while (!q.isEmpty()) {
			// Get the count of the elements in the queue,
			// this is also the count of elements present at the current level
			int n = q.size();
			// Loop through the elements of the current level
			for (int i = 0; i < n; i++) {
				Node temp = q.poll();
				// If the key is found we check if there is any element next to it and return
				// the answer accordingly
				if (temp.data == k) {
					if (i != n - 1) {
						return q.peek();
					} else {
						return null;
					}
				}
				// While the current level elements are processed we push their children into
				// the queue
				if (temp.left != null)
					q.add(temp.left);
				if (temp.right != null)
					q.add(temp.right);
			}
		}

		// We reach here if given key x doesn't exist in tree
		return null;
	}
}
