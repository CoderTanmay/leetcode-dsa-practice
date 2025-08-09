package BinaryTrees;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class BSTProbs {

//1.	Given the root of a binary search tree and a TreeNode p in it, return the in-order successor of that TreeNode 
//	in the BST.If the given TreeNode has no in-order successor in the tree, return null. 
//			The successor of a TreeNode p is the TreeNode with the smallest key greater than p.val.
	List<TreeNode> list = new ArrayList<>();

	// returns the inorder successor of the TreeNode x in BST (rooted at 'root')
	public TreeNode inorderSuccessor(TreeNode root, TreeNode x) {
		dfsInorder(root, x);
		for (int i = 0; i < list.size(); i++) {
			if (list.get(i).val == x.val && i + 1 < list.size())
				return list.get(i + 1);
		}
		return null;
	}

	public void dfsInorder(TreeNode root, TreeNode x) {
		if (root == null)
			return;
		dfsInorder(root.left, x);
		list.add(root);
		dfsInorder(root.right, x);
	}

//	2. https://leetcode.com/problems/range-sum-of-bst/description/
//	Given the root node of a binary search tree and two integers low and high, 
//	return the sum of values of all nodes with a value in the inclusive range [low, high].
	int sum = 0;

	public int rangeSumBST(TreeNode root, int low, int high) {
		dfs(root, low, high);
		return sum;
	}

	void dfs(TreeNode root, int low, int high) {
		if (root == null)
			return;
		if (root.val <= high && root.val >= low)
			sum += root.val;
		if (root.val > low)
			dfs(root.left, low, high);
		if (root.val < high)
			dfs(root.right, low, high);
	}
//	3.Given the root of a binary search tree and a target value, 
//	return the value in the BST that is closest to the target.

	int ans = 0;
	double min = Integer.MIN_VALUE;

	int getClosest(TreeNode root, double target) {

		return ans;
	}

	void helper(TreeNode root, double target) {
		if (root == null)
			return;
		double difference = root.val - target;
		if (difference < min) {
			min = difference;
			ans = root.val;
		}
		if (difference < 0)
			helper(root.right, target);
		else
			helper(root.left, target);
	}

//	https://leetcode.com/problems/validate-binary-search-tree/
//	Given the root of a binary tree, determine if it is a valid binary search tree (BST).
	public boolean isValidBST(TreeNode root) {
		Long max = Long.MAX_VALUE;
		Long min = Long.MIN_VALUE;
		return isValidBST(root, max, min);
	}

	boolean isValidBST(TreeNode root, Long max, Long min) {
		if (root == null)
			return true;
		if ((root.val <= min) || (root.val >= max))
			return false;
		return isValidBST(root.left, Long.valueOf(root.val), min)
				&& isValidBST(root.right, max, Long.valueOf(root.val));
	}

//	5.Given the root of a binary tree, find the largest subtree, which is also a Binary Search Tree (BST), 
//	where the largest means subtree has the largest number of nodes.

	boolean isBST(TreeNode root, Long min, Long max) {
		if (root == null)
			return true;
		if (root.val <= min || root.val >= max)
			return false;
		return isBST(root.left, min, Long.valueOf(root.val)) && isBST(root.right, Long.valueOf(root.val), max);
	}

	int count(TreeNode root) {
		if (root == null)
			return 0;
		return 1 + count(root.left) + count(root.right);
	}

	public int largestBSTSubtree(TreeNode root) {
		if (root == null)
			return 0;
		if (isBST(root, Long.MIN_VALUE, Long.MAX_VALUE)) {
			return count(root);
		}
		int l = largestBSTSubtree(root.left);
		int r = largestBSTSubtree(root.right);

		return Integer.max(l, r);

	}// function closed

//	6.Given the root of a Binary Search Tree (BST),
//	return the minimum difference between the values of any two different nodes in the tree.
	int min2 = Integer.MAX_VALUE;
	List<Integer> list2 = new ArrayList();

	public int getMinimumDifference(TreeNode root) {
		dfsInorder(root);
		for (int i = 1; i < list.size(); i++) {
			int dif = list2.get(i) - list2.get(i - 1);
			min = Math.min(dif, min);
		}
		return min2;
	}

	void dfsInorder(TreeNode root) {
		if (root == null)
			return;
		dfsInorder(root.left);
		list2.add(root.val);
		dfsInorder(root.right);
	}

//	https://leetcode.com/problems/maximum-sum-bst-in-binary-tree/
	// Class to store information about each subtree during DFS traversal
	class NodeInfo {
		boolean isBST; // Indicates if the subtree is a valid BST
		int min, max; // Tracks the min and max values in the subtree
		int sum; // Sum of all nodes in the subtree

		NodeInfo(boolean isBST, int min, int max, int sum) {
			this.isBST = isBST;
			this.min = min;
			this.max = max;
			this.sum = sum;
		}
	}

	private int maxSum = 0; // Variable to keep track of the maximum BST sum found

	public int maxSumBST(TreeNode root) {
		dfs(root); // Start DFS traversal from the root
		return maxSum; // Return the maximum BST sum found
	}

	private NodeInfo dfs(TreeNode node) {
		// Base case: If the node is null, return a valid empty BST
		if (node == null) {
			return new NodeInfo(true, Integer.MAX_VALUE, Integer.MIN_VALUE, 0);
		}

		// Recursively process the left and right subtrees
		NodeInfo left = dfs(node.left);
		NodeInfo right = dfs(node.right);

		// Check if the current subtree satisfies BST properties
		if (left.isBST && right.isBST && node.val > left.max && node.val < right.min) {
			// Current subtree is a valid BST, compute its sum
			int sum = node.val + left.sum + right.sum;
			maxSum = Math.max(maxSum, sum); // Update the global maximum sum

			// Return new NodeInfo for this subtree
			return new NodeInfo(true, Math.min(node.val, left.min), Math.max(node.val, right.max), sum);
		} else {
			// If it's not a BST, return invalid info
			return new NodeInfo(false, 0, 0, 0);
		}
	}
}
