package Heap;

import java.util.List;
import java.util.PriorityQueue;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
class ListNode {
	int val;
	ListNode next;

}

class Node {
	int data;
	Node left, right;

	Node(int item) {
		data = item;
		left = right = null;
	}
}

public class Probs {
//	1.Given an integer array, find k’th largest element in the array where k is a positive integer less 
//	than or equal to the length of array.

	public static int findKthLargest(List<Integer> arr, int k) {
		// base case
		if (arr == null || arr.size() < k) {
			throw new IllegalArgumentException("Array is too small or null");
		}

		// create a min-heap using the `PriorityQueue` class and insert
		// the first `k` array elements into the heap
		PriorityQueue<Integer> pq = new PriorityQueue<>(arr.subList(0, k));

		// do for remaining array elements
		for (int i = k; i < arr.size(); i++) {
			// if the current element is more than the root of the heap
			if (arr.get(i) > pq.peek()) {
				// replace root with the current element
				pq.poll();
				pq.add(arr.get(i));
			}
		}

		// return the root of the min-heap
		return pq.peek();
	}
//	TC: O(nlogk)
//	SC: O(n)

//    2. Given n ropes of different lengths, connect them into a single rope with minimum cost. 
//	Assume that the cost to connect two ropes is the same as the sum of their lengths.
//Input:  [5, 4, 2, 8]
// 
//Output: The minimum cost is 36
//  
//[5, 4, 2, 8] –> First, connect ropes of lengths 4 and 2 that will cost 6.
//[5, 6, 8]    –> Next, connect ropes of lengths 5 and 6 that will cost 11.
//[11, 8]      –> Finally, connect the remaining two ropes that will cost 19.
//Therefore, the total cost for connecting all ropes is 6 + 11 + 19 = 36.

	public static int findMinCost(List<Integer> prices) {
		// create a min-heap using `PriorityQueue` class from elements of the list
		PriorityQueue<Integer> pq = new PriorityQueue<>(prices);

		// keep track of the minimum cost so far
		int cost = 0;

		// repeat till heap size is reduced to one
		while (pq.size() > 1) {
			// Extract the top two elements from the min-heap
			int x = pq.poll();
			int y = pq.poll();

			// calculate the cost of the extracted values
			int sum = x + y;

			// insert the cost back to the min-heap
			pq.add(sum);

			// update the minimum cost
			cost += sum;
		}

		return cost;
	}

//	3. Given an infinite stream of integers, return the element
//			representing the k'th largest element in the stream.
	class MinHeap {
		final PriorityQueue<Integer> pq;
		final int k;

		public MinHeap(int k) {
			this.k = k;
			pq = new PriorityQueue<>(k);
		}

		public int add(int n) {
			// if the min-heap's size is less than `k`, push the current element into the
			// min-heap
			if (pq.size() < k) {
				pq.add(n);
			}
			// otherwise, if the current element is more than the smallest element in the
			// min-heap,
			// remove the smallest element from the heap and push the current element
			else if (pq.peek() < n) {
				pq.poll();
				pq.add(n);
			}

			// if the size of the min-heap reaches `k`, return the top element
			if (pq.size() == k) {
				return pq.peek();
			} else {
				return -1;
			}
		}
	}
//	    4. Given M sorted lists of variable length, merge them efficiently in sorted order.
//
//	    Input:  4 sorted lists of variable length
//	     
//	    [10, 20, 30, 40]
//	    [15, 25, 35]
//	    [27, 29, 37, 48, 93]
//	    [32, 33]
//	     
//	    Output:
//	     
//	    [10, 15, 20, 25, 27, 29, 30, 32, 33, 35, 37, 40, 48, 93]

	public ListNode mergeKLists(ListNode[] lists) {
		ListNode result = new ListNode();
		PriorityQueue<ListNode> pq = new PriorityQueue<ListNode>((o1, o2) -> {
			return o1.val - o2.val;
		});

		for (int i = 0; i < lists.length; i++) {
			if (lists[i] != null) {
				int val = lists[i].val;
				lists[i] = lists[i].next;
				pq.add(new ListNode(val, lists[i]));
			}

		}
		// Temp node to iterate and create a result
		ListNode temp = result;
		while (!pq.isEmpty()) {
			ListNode n = pq.poll();
			temp.next = n;
			temp.next.val = n.val;
			temp = temp.next;
			if (n.next != null) {
				pq.add(n.next);
			}
		}
		return result.next;
	}
//		TC: O(N.log(M))
//		as the heap has size M, and we pop and push exactly N times, where N is the total number of elements. 
//		Note that each pop/push operation takes O(log(M)) time.

//*****	    5. Given a binary tree, check if it is a min-heap or not. In order words, ******
//		the binary tree must be a complete binary tree where each node has a higher value 
//		than its parent’s value.
//
//	    For example, the following binary tree is a min-heap:
// A very good Question

	static int size(Node root) {
		if (root == null) {
			return 0;
		}
		return 1 + size(root.left) + size(root.right);
	}

	// Function to check if a given binary tree is a complete binary tree
	// and each node has a higher value than its parent
	static boolean isHeap(Node root, int i, int n) {
		// base case
		if (root == null) {
			return true;
		}

		// not complete binary tree: out of valid index range
		if (i >= n) {
			return false;
		}

		// current node has a higher value than its left or right child
		if ((root.left != null && root.left.data <= root.data)
				|| (root.right != null && root.right.data <= root.data)) {
			return false;
		}

		// check for left and right subtree
		return isHeap(root.left, 2 * i + 1, n) && isHeap(root.right, 2 * i + 2, n);
	}

	// Function to check if a given binary tree is a min-heap or not
	public static boolean isHeap(Node root) {
		int i = 0;
		return isHeap(root, i, size(root));
	}
}
