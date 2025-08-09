package BinaryTrees;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.TreeMap;

public class Probs {
	int sum = 0;
	int maxDepth = 1;
	TreeMap<Integer, ArrayList<Integer>> map = new TreeMap<>();

//	https://leetcode.com/problems/symmetric-tree/description/?submissionId=1171459215
//    1. Given two Binary Trees, write a function that returns true if two trees
//    are mirror of each other, else false. For example, 
//    the function should return true for following input trees.

	public boolean isSymmetric(TreeNode root) {
		if (root == null)
			return true;
		return isSymmetric(root.left, root.right);
	}

	public boolean isSymmetric(TreeNode left, TreeNode right) {

		if (right == null && left == null)
			return true;

		if (right != null && left == null || left != null && right == null)
			return false;

		return left.val == right.val && isSymmetric(left.left, right.right) && isSymmetric(left.right, right.left);

	}

//    2. Given a binary tree and an array, the task is to find if the given array sequence is present 
//    as a root-to-leaf path in given tree.
//
//
//Input : arr[] = {5, 2, 4, 8} for above tree
//Output: "Path Exist"
//Input :  arr[] = {5, 3, 4, 9} for above tree
//Output: "Path does not Exist"
	public boolean existPathUtil(TreeNode root, int arr[], int n, int index) {
		// If root is NULL or reached end of the array
		if (root == null || index == n)
			return false;
		// If current TreeNode is leaf
		if (root.left == null && root.right == null) {
			if ((root.val == arr[index]) && (index == n - 1))
				return true;

			return false;
		}

		// If current TreeNode is equal to arr[index] this means
		// that till this level path has been matched and
		// remaining path can be either in left subtree or
		// right subtree.
		return ((index < n) && (root.val == arr[index])
				&& (existPathUtil(root.left, arr, n, index + 1) || existPathUtil(root.right, arr, n, index + 1)));
	}

	// Function to check given sequence of root
	// to leaf path exist in tree or not.
	// index : current element in sequence of root to
	// leaf path
	public boolean existPath(TreeNode root, int arr[], int n, int index) {
		if (root == null)
			return (n == 0);

		return existPathUtil(root, arr, n, 0);
	}

//3.Given a binary tree, where every TreeNode value is a Digit from 1-9.
//Find the sum of all the numbers which are formed from root to leaf paths. 
//
//
//
//Output: 1026
//Explanation:
//The root-to-leaf path 4->9->5 represents the number 495.
//The root-to-leaf path 4->9->1 represents the number 491.
//The root-to-leaf path 4->0 represents the number 40.
//Therefore, sum = 495 + 491 + 40 = 1026.

	// Returns sum of all root to leaf paths. The first parameter is
	// root of current subtree, the second parameter is value of the
	// number formed by nodes from root to this TreeNode
	int treePathsSumUtil(TreeNode TreeNode, int val) {
		// Base case
		if (TreeNode == null)
			return 0;

		// Update val
		val = (val * 10 + TreeNode.val);

		// if current TreeNode is leaf, return the current value of val
		if (TreeNode.left == null && TreeNode.right == null)
			return val;

		int l = treePathsSumUtil(TreeNode.left, val);
		int r = treePathsSumUtil(TreeNode.right, val);

		return l + r;

	}// function closed

	// A wrapper function over treePathsSumUtil()
	int treePathsSum(TreeNode TreeNode) {
		// Pass the initial value as 0 as there is nothing above root
		return treePathsSumUtil(TreeNode, 0);

	}// function closed

//	4.Given the root of a binary tree, return the sum of values of nodes with an even-valued grandparent.
//	If there are no nodes with an even-valued grandparent, return 0.
//			A grandparent of a TreeNode is the parent of its parent if it exists.
//			Input: root = [6,7,8,2,7,1,3,9,null,1,4,null,null,null,5]
//			Output: 18
//			Explanation: The red nodes are the nodes with even-value grandparent while the blue nodes are the even-value grandparents.

	void helper(TreeNode root) {
		if (root == null)
			return;

		if (root.val % 2 == 0) {
			if (root.left != null) {
				if (root.left.left != null)
					sum += root.left.left.val;

				if (root.left.right != null)
					sum += root.left.right.val;

			}

			if (root.right != null) {
				if (root.right.left != null)
					sum += root.right.left.val;

				if (root.right.right != null)
					sum += root.right.right.val;

			}
		} // if closed

		helper(root.left);
		helper(root.right);

	}

	int sumEvenGrandparent(TreeNode root) {

		if (root == null)
			return 0;
		helper(root);
		return sum;

	}// function closed


//	https://leetcode.com/problems/deepest-leaves-sum/description/?submissionId=1170906744
//	5. Given the root of a binary tree, return the sum of values of its deepest leaves.

//			Input: root = [1,2,3,4,5,null,6,7,null,null,null,null,8]
//			Output: 15

	public int deepestLeavesSum(TreeNode root) {
		if (root == null)
			return 0;
		// int height = maxDepth(root,0);
		// System.out.print(height);
		recursiveF(root, 1);
		return sum;
	}

	public int maxDepth(TreeNode root, int height) {
		if (root == null)
			return height;
		return Math.max(maxDepth(root.left, height + 1), maxDepth(root.right, height + 1));
	}

	public void recursiveF(TreeNode root, int curLevel) {
		if (root == null)
			return;
		if (curLevel > maxDepth) {
			sum = 0;
			maxDepth = curLevel;
		}
		;
		if (maxDepth == curLevel && root.left == null && root.right == null) {
			System.out.print(maxDepth);
			sum = sum + root.val;
		}
		recursiveF(root.left, curLevel + 1);
		recursiveF(root.right, curLevel + 1);
	}

//	1. Consider lines with a slope of -1 that cross through nodes.
//	Print all diagonal elements in a binary tree that belong to the same line,
//	given a binary tree.given
//	https://www.geeksforgeeks.org/problems/diagonal-traversal-of-binary-tree/1?utm_source=geeksforgeeks&utm_medium=article_practice_tab&utm_campaign=article_practice_tab

	public ArrayList<Integer> diagonal(TreeNode root) {
		ArrayList<Integer> list = new ArrayList<Integer>();
		recursiveF(root, 1);
		for (Map.Entry<Integer, ArrayList<Integer>> entry : map.entrySet()) {
			int k = entry.getKey();
			List<Integer> l = map.get(k);
			for (int i = 0; i < l.size(); i++) {
				list.add(l.get(i));
			}
		}
		return list;
	}

	void recursivedfsDiagnolTraversal(TreeNode root, int level) {

		if (root == null)
			return;
		if (map.containsKey(level)) {
			List<Integer> list = map.get(level);
			list.add(root.val);
		} else {
			ArrayList<Integer> list = new ArrayList<Integer>();
			list.add(root.val);
			map.put(level, list);
		}
		recursiveF(root.left, level + 1);
		recursiveF(root.right, level);
	}

//    2. A path in a binary tree is a sequence of nodes where each pair of adjacent nodes in the sequence has an 
//	edge connecting them.A TreeNode can only appear in the sequence at most once. 
//		Note that the path does not need to pass through the root.
//		The path sum of a path is the sum of the TreeNode's values in the path. 
//		Given the root of a binary tree, return the maximum path sum of any non-empty path.
//	https://leetcode.com/problems/binary-tree-maximum-path-sum/submissions/1188300388/

	int max = 0;

	public int maxPathSum(TreeNode root) {
		max = root.val;
		recurseMaxPath(root);
		return Math.max(max, recurseMaxPath(root));
	}

	int recurseMaxPath(TreeNode root) {
		if (root == null)
			return 0;
		int left = Math.max(0, recurseMaxPath(root.left));
		int right = Math.max(0, recurseMaxPath(root.right));
		// If left or right is < 0 , ignore that path
		int val = Math.max(left, right);

		// Max val can be either max of left + right or it can be curr + left + right
		max = Math.max(max, root.val + left + right);
		// You can only traverse either left or right, so you need to send max of
		// left,right
		return root.val + val;
	}

	int preIndex = 0;
	HashMap<Integer, Integer> inMap = new HashMap<>();

//	https://leetcode.com/problems/construct-binary-tree-from-preorder-and-inorder-traversal/
	public TreeNode buildTree(int[] preorder, int[] inorder) {
		initializeMap(inorder);
		TreeNode root = createTree(preorder, inorder, 0, inorder.length - 1);
		printTreePreOrder(root);
		return root;
	}

	TreeNode createTree(int[] preorder, int[] inorder, int inStart, int inEnd) {

		if (preIndex >= preorder.length || inStart > inEnd)
			return null;
		int val = preorder[preIndex++];
		TreeNode root = new TreeNode(val);
		int elementIndex = inMap.get(val);
		root.left = createTree(preorder, inorder, inStart, elementIndex - 1);
		root.right = createTree(preorder, inorder, elementIndex + 1, inEnd);

		return root;
	}

	void initializeMap(int[] inorder) {
		inMap = new HashMap<>();
		for (int i = 0; i < inorder.length; i++) {
			inMap.put(inorder[i], i);
		}
	}

	void printTreePreOrder(TreeNode root) {
		System.out.println(" " + root.val + " ->");
		if (root.left != null)
			printTreePreOrder(root.left);
		if (root.right != null)
			printTreePreOrder(root.right);
	}

	int postIndex = 0;

	public TreeNode buildPostTree(int[] inorder, int[] postorder) {
		postIndex = postorder.length - 1;
		initializeMap(inorder);
		TreeNode root = createPostTree(postorder, inorder, 0, inorder.length - 1);
		printTreePreOrder(root);
		return root;
	}

	public TreeNode createPostTree(int[] postorder, int[] inorder, int inStart, int inEnd) {

		if (postIndex < 0 || inStart > inEnd)
			return null;
		int val = postorder[postIndex--];
		TreeNode root = new TreeNode(val);
		System.out.println("val " + root.val);
		int elIndex = inMap.get(val);
		root.right = createPostTree(postorder, inorder, elIndex + 1, inEnd);
		root.left = createPostTree(postorder, inorder, inStart, elIndex - 1);
		return root;
	}

//    5.  Given a binary tree, find the lowest common ancestor (LCA) of two given nodes in the tree.
//According to the definition of LCA on Wikipedia: “The lowest common ancestor is defined between two nodes p and q
//as the lowest TreeNode in T that has both p and q as descendants 
//(where we allow a TreeNode to be a descendant of itself).”
//	https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-tree/
	public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
		return getLCA(root, p, q);
	}

	private TreeNode getLCA(TreeNode root, TreeNode p, TreeNode q) {
		if (root == null)
			return null;
		if (root.val == p.val || root.val == q.val)
			return root;

		TreeNode left = getLCA(root.left, p, q);
		TreeNode right = getLCA(root.right, p, q);

		// Case for p = 1 & q = 2
//				3
//			1		2	

		if (left != null && right != null)
			return root;

		// Case for p = 1 & q = 2
//				3
//			2			
//		1					

		if (left != null && right == null)
			return left;

		// Case for p = 1 & q = 2
		// 3
		// 2
		// 1
		if (right != null && left == null)
			return right;

		return null;
	}

	TreeNode findLCA(TreeNode TreeNode, int n1, int n2) {
		// Base case
		if (TreeNode == null)
			return null;

		// If either n1 or n2 matches with root's key,
		// report the presence by returning root (Note that
		// if a key is ancestor of other, then the ancestor
		// key becomes LCA
		if (TreeNode.val == n1 || TreeNode.val == n2)
			return TreeNode;

		// Look for keys in left and right subtrees
		TreeNode left_lca = findLCA(TreeNode.left, n1, n2);
		TreeNode right_lca = findLCA(TreeNode.right, n1, n2);

		// If both of the above calls return Non-NULL, then
		// one key is present in once subtree and other is
		// present in other, So this TreeNode is the LCA
		if (left_lca != null && right_lca != null)
			return TreeNode;

		// Otherwise check if left subtree or right subtree
		// is LCA
		return (left_lca != null) ? left_lca : right_lca;
	}
//TC: O(n)
//SC: O(h) where n is the number of nodes in tree and h is the height of tree.
//	1.	Given a Binary Tree with distinct nodes. Given two nodes node1 and node2,
//		check if the two nodes lies in the same subtree of the root TreeNode.
//		That is, either of the left and right subtrees of the root TreeNode.

	boolean checkIfTwoNodesLieInSubtree(TreeNode root, TreeNode p, TreeNode q) {
		if (root == null)
			return false;
		return (checkIfNodeExists(root.left, p) && checkIfNodeExists(root.left, q))
				|| (checkIfNodeExists(root.right, p) && checkIfNodeExists(root.right, q));

	}

	boolean checkIfNodeExists(TreeNode root, TreeNode nodeToSearch) {
		if (root == null)
			return false;
		if (root.val == nodeToSearch.val)
			return true;

		return checkIfNodeExists(root.left, nodeToSearch) || checkIfNodeExists(root.right, nodeToSearch);
	}

//	2.Given a binary tree and a TreeNode, print all cousins of given TreeNode.
//	Note that siblings should not be printed.
//	https://www.geeksforgeeks.org/print-cousins-of-a-given-TreeNode-in-binary-tree/
	static void printCousins(TreeNode root, TreeNode node_to_find) {
		// if the given TreeNode
		// is the root itself,
		// then no nodes would
		// be printed
		if (root == node_to_find) {
			System.out.print("Cousin Nodes :" + " None" + "\n");
			return;
		}

		Queue<TreeNode> q = new LinkedList<TreeNode>();
		boolean found = false;
		int size_ = 0;
		TreeNode p = null;
		q.add(root);

		while (q.isEmpty() == false && found == false) {

			size_ = q.size();
			while (size_-- > 0) {
				p = q.peek();
				q.remove();

				// if current TreeNode's left
				// or right child is the
				// same as the TreeNode to find,
				// then make found = true,
				// and don't push any of them
				// into the queue, as we don't
				// have to print the siblings
				if ((p.left == node_to_find || p.right == node_to_find)) {
					found = true;
				} else {
					if (p.left != null)
						q.add(p.left);
					if (p.right != null)
						q.add(p.right);
				}

			}
		}

		// if found == true then the
		// queue will contain the
		// cousins of the given TreeNode
		if (found == true) {
			System.out.print("Cousin Nodes : ");
			size_ = q.size();

			// size_ will be 0 when
			// the TreeNode was at the
			// level just below the
			// root TreeNode.
			if (size_ == 0)
				System.out.print("None");

			for (int i = 0; i < size_; i++) {
				p = q.peek();
				q.poll();

				System.out.print(p.val + " ");
			}
		} else {
			System.out.print("TreeNode not found");
		}

		System.out.println("");
		return;
	}

//	3. Find the distance between two keys in a binary tree, no parent pointers are given.
//	The distance between two nodes is the minimum number of edges to be traversed to reach one 
//	TreeNode from another.
	public static TreeNode LCA(TreeNode root, int n1, int n2) {
		if (root == null)
			return root;
		if (root.val == n1 || root.val == n2)
			return root;

		TreeNode left = LCA(root.left, n1, n2);
		TreeNode right = LCA(root.right, n1, n2);

		if (left != null && right != null)
			return root;
		if (left == null && right == null)
			return null;
		if (left != null)
			return LCA(root.left, n1, n2);
		else
			return LCA(root.right, n1, n2);
	}

	// Returns level of key k if it is present in
	// tree, otherwise returns -1
	public static int findLevel(TreeNode root, int a, int level) {
		if (root == null)
			return -1;
		if (root.val == a)
			return level;
		int left = findLevel(root.left, a, level + 1);
		if (left == -1)
			return findLevel(root.right, a, level + 1);
		return left;
	}

	public static int findDistance(TreeNode root, int a, int b) {
		TreeNode lca = LCA(root, a, b);

		int d1 = findLevel(lca, a, 0);
		int d2 = findLevel(lca, b, 0);

		return d1 + d2;
	}

//	4. Given a Binary Tree where each node has positive and negative values. 
//	Convert this to a tree where each node contains the sum of the left and right sub trees in the original tree.
//	The values of leaf nodes are changed to 0.
	int toSumTree(TreeNode Node) {

		if (Node == null)
			return 0;

		// recurse the left subtree
		int l = toSumTree(Node.left);
		// recurse the right subtree
		int r = toSumTree(Node.right);
		// storing the temp value of root value
		int temp = Node.val;
		// update the root node
		Node.val = l + r;
		// return the recurse value
		return temp + l + r;
	}

//	5. Given the root of a binary tree, the value of a target node target, and an integer k,
//	return an array of the values of all nodes that have a distance k from the target node.
//
//	You can return the answer in any order.
//	https://leetcode.com/problems/all-nodes-distance-k-in-binary-tree/description/
	List<Integer> list = new ArrayList<>();
	// This is a map of node: nodes's parent
	HashMap<TreeNode, TreeNode> parentRef = new HashMap<>();

	public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
		// Divide this prob into 3 parts
		// 1. create a parent map
		// 2. identify target node and start the bfs from there
		// 3. Finding nodes at k dist is easy for downward nodes
		// but for ancestor nodes, we add them as well in the queue.
		// so in a way, we are moving downwards and upwards till k distance
		// Root node has no parent
		getParents(root, null);
		getdistanceK(target, k);
		return list;
	}

	private void getParents(TreeNode root, TreeNode parent) {
		if (root == null)
			return;
		parentRef.put(root, parent);
		getParents(root.left, root);
		getParents(root.right, root);
	}

	private void getdistanceK(TreeNode target, int k) {
		// Visited map is needed
		// Because when we try adding parent , it might be the prev node.
		// We dont wanna do that
//							3
//					5					1
//			6			  2			0		8
//					7			4

		// Say target -> 5 & k = 2
		// We start at 5 ;
//		we add left -> 6; right -> 2 & parent : 3
		// then we move to 6
		// here left right both are null, parent 5 will be added again
		// We dont want to iterate through the same node again
		// Hence visited is needed

		HashMap<TreeNode, Integer> visitedMap = new HashMap<>();
		Queue<TreeNode> queue = new LinkedList<>();
		queue.add(target);
		int qlen = queue.size();
		while (!queue.isEmpty()) {
			TreeNode cur = queue.poll();
			visitedMap.put(cur, 1);
			qlen--;
			if (cur.left != null && !visitedMap.containsKey(cur.left))
				queue.add(cur.left);
			if (cur.right != null && !visitedMap.containsKey(cur.right))
				queue.add(cur.right);
			if (parentRef.get(cur) != null && !visitedMap.containsKey(parentRef.get(cur)))
				queue.add(parentRef.get(cur));

			if (qlen == 0) {
				k--;
				qlen = queue.size();
				if (k == 0)
					break;
			}
		}

		while (!queue.isEmpty()) {
			list.add(queue.poll().val);
		}

	}

//	https://leetcode.com/problems/amount-of-time-for-binary-tree-to-be-infected/description/
	public int amountOfTime(TreeNode root, int start) {
		if (root == null || (root.left == null && root.right == null))
			return 0;
		getParents(root, null);
		return getminTime(dfs(root, start));
	}

	TreeNode dfs(TreeNode root, int start) {
		if (root == null)
			return null;
		if (root.val == start)
			return root;
		TreeNode left = dfs(root.left, start);
		TreeNode right = dfs(root.right, start);
		if (left != null)
			return left;
		else
			return right;
	}

	private int getminTime(TreeNode start) {
		// Visited map is needed
		// Because when we try adding parent , it might be the prev node.
		// We dont wanna do that
//							3
//					5					1
//			6			  2			0		8
//					7			4

		// Say target -> 5 & k = 2
		// We start at 5 ;
//		we add left -> 6; right -> 2 & parent : 3
		// then we move to 6
		// here left right both are null, parent 5 will be added again
		// We dont want to iterate through the same node again
		// Hence visited is needed
		// Min time is -1 because , startNode is already infected
		// So queue.len will be 0 and minTime++ will be 1 after iterating thru startNode
		// To neutralize that , we start with -1
		int minTime = -1;
		HashMap<TreeNode, Integer> visitedMap = new HashMap<>();
		Queue<TreeNode> queue = new LinkedList<>();
		queue.add(start);
		int qlen = queue.size();
		while (!queue.isEmpty()) {
			TreeNode cur = queue.poll();
			visitedMap.put(cur, 1);
			qlen--;
			if (cur.left != null && !visitedMap.containsKey(cur.left))
				queue.add(cur.left);
			if (cur.right != null && !visitedMap.containsKey(cur.right))
				queue.add(cur.right);
			if (parentRef.get(cur) != null && !visitedMap.containsKey(parentRef.get(cur)))
				queue.add(parentRef.get(cur));

			if (qlen == 0) {
				minTime++;
				qlen = queue.size();
			}
		}

		return minTime;

	}
}
