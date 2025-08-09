package Heap;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Probs prob = new Probs();
//		prob.findKthLargest(new int[] { 3, 2, 1, 5, 6, 4 }, 2);
//		lists = [[1,4,5],[1,3,4],[2,6]]
		ListNode l1 = getLL(new int[] { 1, 4, 5 });
		ListNode l2 = getLL(new int[] { 1, 3, 4 });
		ListNode l3 = getLL(new int[] { 2, 6 });
		ListNode[] lists = new ListNode[] { l1, l2, l3 };
		prob.mergeKLists(lists);
		
		checkIfBSTIsBalancedAndIsMinHeap();
	}

	private static void checkIfBSTIsBalancedAndIsMinHeap() {
		Node root = new Node(10);
		root.left = new Node(15);
		root.right = new Node(30);
		root.left.left = new Node(40);
		root.left.right = new Node(50);
		root.right.left = new Node(100);
		if (Probs.isHeap(root)) {
			System.out.println("The given binary tree is a min-heap");
		} else {
			System.out.println("The given binary tree is not a min-heap");
		}
	}

	static ListNode getLL(int[] arr) {
		ListNode head = new ListNode(arr[0], null);
		ListNode prev = head;
		for (int i = 1; i < arr.length; i++) {
			ListNode next = new ListNode(arr[i], null);
			prev.next = next;
			prev = next;
		}
		return head;
	}
}
