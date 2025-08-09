package LinkedList;

class ListNode {
	int val;
	ListNode next;

	ListNode() {
	}

	ListNode(int val) {
		this.val = val;
	}

	ListNode(int val, ListNode next) {
		this.val = val;
		this.next = next;
	}

	static void print(ListNode head) {
		System.out.println();
		ListNode curNode = head;
		while (curNode != null) {
			System.out.print(curNode.val + "->");
			curNode = curNode.next;
		}
	}
}

public class Probs {
//	1.Given the head of a singly linked list, return the middle node of the linked list.
//			If there are two middle nodes, return the second middle node.

	public ListNode middleNode(ListNode head) {
		ListNode fastPtr = head;
		ListNode slowPtr = head;
		while (fastPtr != null && fastPtr.next != null) {
			slowPtr = slowPtr.next;
			fastPtr = fastPtr.next.next;
		}
		if (fastPtr != null)
			slowPtr = slowPtr.next;
		System.out.println("Middle node is " + slowPtr.val);
		return slowPtr;

	}

//	2. Given the head of a singly linked list, reverse the list, and return the reversed list.
	public ListNode reverseList(ListNode head) {
		ListNode prev = null;
		ListNode cur = head;
		ListNode next = null;
		while (cur != null) {
			next = cur.next;
			cur.next = prev;
			prev = cur;
			cur = next;
		}
		ListNode.print(prev);
		return prev;
	}

//	https://leetcode.com/problems/intersection-of-two-linked-lists/description/
//    2. Given the heads of two singly linked-lists headA and headB, 
//	return the node at which the two lists intersect. If the two linked lists have no intersection at all,
//			return null.
//For example, the following two linked lists begin to intersect at node c1:
	public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
		int lenA = 0;
		int lenB = 0;
		ListNode curA = headA;
		ListNode curB = headB;

		while (curA != null) {
			lenA++;
			curA = curA.next;
		}
		while (curB != null) {
			lenB++;
			curB = curB.next;
		}
		curA = headA;
		curB = headB;
		int diff = 0;
		if (lenA > lenB) {
			diff = lenA - lenB;
			while (diff > 0) {
				curA = curA.next;
				diff--;
			}
		} else if (lenB > lenA) {
			diff = lenB - lenA;
			while (diff > 0) {
				curB = curB.next;
				diff--;
			}
		}

		while (curA != null && curB != null) {
			if (curA == curB) {
				return curA;
			}
			curA = curA.next;
			curB = curB.next;
		}
		return null;
	}

//	public ListNode deleteDuplicates(ListNode head) {
//		ListNode cur = head;
//		ListNode prev = cur;
//		while (cur != null) {
//			if (cur.val != prev.val) {
//				prev.next = cur;
//				prev = cur;
//			}
//			cur = cur.next;
//		}
//		if (prev != null)
//			prev.next = null;
//		return head;
//	}

//    4. Remove duplicate elements from sorted linked list.
//For example, if the given linked list is 1->2->2->2->5->6 then the output should be 1->2->5->6.
	public void removeDuplicates(ListNode head) {

		if (head == null)
			return;

		ListNode curNode = head;
		while (curNode != null) {
			ListNode next = curNode.next;
			if (next != null && next.val == curNode.val) {
				// Duplicate found
				curNode.next = next.next;
			} else
				curNode = curNode.next;
		}
		ListNode.print(head);

	}

	class Node {
		int val;
		Node next;
		Node random;

		public Node(int val) {
			this.val = val;
			this.next = null;
			this.random = null;
		}
	}

//5.	Clone a linked list with next and random pointer.
	public Node copyRandomList(Node head) {
		if (head == null)
			return null;

		// Step 1: Clone each node and insert right after the original node
		Node cur = head;
		while (cur != null) {
			Node clone = new Node(cur.val);
			clone.next = cur.next;
			cur.next = clone;
			cur = clone.next;
		}

		// Step 2: Set random pointers of the cloned nodes
		cur = head;
		while (cur != null) {
			if (cur.random != null) {
				cur.next.random = cur.random.next;
			}
			cur = cur.next.next;
		}

		// Step 3: Separate the original and the cloned list
		Node dummy = new Node(0); // Dummy node to hold the head of copied list
		Node copyCur = dummy;
		cur = head;

		while (cur != null) {
			Node clone = cur.next;
			cur.next = clone.next; // restore original list
			copyCur.next = clone; // build copied list
			copyCur = copyCur.next;
			cur = cur.next;
		}

		return dummy.next;
	}

	public ListNode reverseBetween_v2(ListNode head, int left, int right) {

		ListNode startPrev = head;
		ListNode startNode = null;
		ListNode prev = null;
		ListNode next = null;
		ListNode cur = head;

		int count = 1;
		// Will set lastNode of list 1
		while (count < left & cur != null) {
			startPrev = cur;
			cur = cur.next;
			count++;
		}
		startNode = cur;
		// Reverse
		while (count <= right && cur != null) {
			next = cur.next;
			cur.next = prev;
			prev = cur;
			cur = next;
			count++;
		}
		startNode.next = next;
		// If left == 1 the startNode is going to be the first node prior to reversal
		// there wont be any startPrev and the head node will be the prev(reversed list)
		if (left == 1)
			return prev;
		else
			startPrev.next = prev;
		return head;
	}

//	public ListNode reverseBetween(ListNode head, int left, int right) {
//		// We will divide list into 3 parts, left -> reversed-> right
//		if (head == null) {
//			return head;
//		} else {
//			int counter = 1;
//			ListNode curNode = head;
//			ListNode leftNode = head;
//			while (counter < left && curNode.next != null) {
//				counter++;
//				leftNode = curNode;
//				curNode = curNode.next;
//			}
//			// Here,we have found the starting node of reversing.
//			// We are storing the left node for later use.
//			ListNode temp = null;
//			ListNode next = null;
//			ListNode endNodeOfReversed = curNode;
//			// Start reversing between left and right
//			while (curNode != null && counter <= right) {
//				counter++;
//				next = curNode.next;
//				curNode.next = temp;
//				temp = curNode;
//				curNode = next;
//			}
//			// Here we have reversed the list and have the starting point of the rightList
//			// into next node.
//			// This condition handles a case where , theres no left list at all.
//			// Thers only the reversed list and right list
//			// So the left list wud be the reversed list,no need to then join left with
//			// reverselist
//			if (left == 1)
//				head = temp;
//			else
//				leftNode.next = temp;
//			endNodeOfReversed.next = next;
//		}
//		return head;
//	}
//    1. Add 1 to a number represented as linked list.
//For example 1999 is represented as (1-> 9-> 9 -> 9) 
//and adding 1 to it should change it to (2->0->0->0) 

	private ListNode addOneUtil(ListNode head) {
		ListNode cur = head;
		ListNode prev = null;
		boolean flag = true;
		while (cur != null && flag) {
			if (cur.val == 9) {
				cur.val = 0;
			} else {
				cur.val = cur.val + 1;
				flag = false;
			}
			prev = cur;
			cur = cur.next;
		}
		if (flag)
			prev.next = new ListNode(1);
		return head;

	}

	ListNode addOneToLL(ListNode head) {
		ListNode rev = reverseList(head);
		ListNode add = addOneUtil(rev);
		ListNode result = reverseList(add);
		ListNode.print(result);
		return result;
	}

//2. Given a linked list, write a function to reverse every k nodes (where k is an input to the function). 
//Input: 1->2->3->4->5->6->7->8->NULL, K = 3 
//Output: 3->2->1->6->5->4->8->7->NULL 
//Input: 1->2->3->4->5->6->7->8->NULL, K = 5 
//Output: 5->4->3->2->1->8->7->6->NULL

	ListNode reverse(ListNode head, int k) {
		if (head == null)
			return null;
		ListNode current = head;
		ListNode next = null;
		ListNode prev = null;

		int count = 0;

		/* Reverse first k ListNodes of linked list */
		while (count < k && current != null) {
			next = current.next;
			current.next = prev;
			prev = current;
			current = next;
			count++;
		}

		/*
		 * next is now a pointer to (k+1)th ListNode Recursively call for the list
		 * starting from current. And make rest of the list as next of first ListNode
		 */
		if (next != null)
			head.next = reverse(next, k);

		// prev is now head of input list
		return prev;
	}

//3.	Given a linked list, check if the linked list has a loop (cycle) or not. 
//	The below diagram shows a linked list with a loop. 
//	Time complexity = O(n) ,space = O(1)
	public void floydTortoiseAndHareAlgo(ListNode head) {
		ListNode slowPtr = head;
		ListNode fastPtr = head;
		while (fastPtr != null) {
			slowPtr = slowPtr.next;
			if (fastPtr.next != null) {
				fastPtr = fastPtr.next.next;
			} else {
				System.out.println("No Cycle Detected !!!");
				return;
			}
			if (slowPtr.val == fastPtr.val) {
				System.out.println("Cycle Detected !!!" + slowPtr.val);
				getCycleStartingNode(head, fastPtr);
				return;
			}
		}
	}

	public void getCycleStartingNode(ListNode slowPtr, ListNode fastPtr) {
		while (slowPtr.val != fastPtr.val) {
			slowPtr = slowPtr.next;
			fastPtr = fastPtr.next;
		}
		System.out.println("Cycle starts at " + slowPtr.val);
		return;
	}
//
//Given a singly linked list of characters, write a function that returns true if the given list is a palindrome, else false.
//Input: R->A->D->A->R->NULL
//Output: Yes

	/*
	 * Function to check if given linked list is palindrome or not
	 */
	boolean isPalindrome(ListNode head) {
		ListNode slow_ptr = head;
		ListNode fast_ptr = head;
		ListNode prev_of_slow_ptr = head;
		ListNode midnode = null; // To handle odd size list
		boolean res = true; // initialize result

		if (head != null && head.next != null) {
			/*
			 * Get the middle of the list. Move slow_ptr by 1 and fast_ptr by 2, slow_ptr
			 * will have the middle node
			 */
			while (fast_ptr != null && fast_ptr.next != null) {
				fast_ptr = fast_ptr.next.next;

				/*
				 * We need previous of the slow_ptr for linked lists with odd elements
				 */
				prev_of_slow_ptr = slow_ptr;
				slow_ptr = slow_ptr.next;
			}

			/*
			 * fast_ptr would become NULL when there are even elements in the list and not
			 * NULL for odd elements. We need to skip the middle node for odd case and store
			 * it somewhere so that we can restore the original list
			 */
			if (fast_ptr != null) {
				midnode = slow_ptr;
				slow_ptr = slow_ptr.next;
			}

			// Now reverse the second half and compare it
			// with first half
			ListNode second_half = slow_ptr;
			prev_of_slow_ptr.next = null; // NULL terminate first half
//            reverse(); // Reverse the second half
//            res = compareLists(head,
//                               second_half); // compare
// 
//            /* Construct the original list back */
//            reverse(); // Reverse the second half again

			if (midnode != null) {
				// If there was a mid node (odd size case)
				// which was not part of either first half
				// or second half.
				prev_of_slow_ptr.next = midnode;
				midnode.next = second_half;
			} else
				prev_of_slow_ptr.next = second_half;
		}
		return res;
	}

//TC: O(N),  
//SC: O(1)

//5.Delete last occurrence of an item from linked list.
//Created Linked list: 1 --> 2 --> 3 --> 4 --> 5 --> 4 --> 4 --> NULL
//List after deletion of 4: 1 --> 2 --> 3 --> 4 --> 5 --> 4 --> NULL

	ListNode deleteLast(ListNode head, int x) {
		ListNode prevOfx = null;
		ListNode nextOfx = null;

		ListNode cur = head;
		ListNode prev = null;

		while (cur != null) {
			if (cur.val == x) {
				prevOfx = prev;
				nextOfx = cur.next;
			}
			prev = cur;
			cur = cur.next;
		}
		prevOfx.next = nextOfx;
		ListNode.print(head);
		return head;
	}

//	https://leetcode.com/problems/merge-two-sorted-lists/
	public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
		if (list1 == null)
			return list2;
		if (list2 == null)
			return list1;
		if (list1.val < list2.val)
			return merge(list1, list2);
		return merge(list2, list1);
	}

	public ListNode merge(ListNode list1, ListNode list2) {
		ListNode head = list1;
		ListNode curNode = head;
		list1 = list1.next;
		while (list1 != null && list2 != null) {
			if (list1.val < list2.val) {
				curNode.next = list1;
				list1 = list1.next;
			} else {
				curNode.next = list2;
				list2 = list2.next;
			}
			curNode = curNode.next;
		}
		if (list1 != null) {
			curNode.next = list1;

		}
		if (list2 != null) {
			curNode.next = list2;
		}
		return head;
	}

//	3. Given a linked list where in addition to the next pointer, each node has a child pointer, 
//    which may or may not point to a separate list. These child lists may have one or more children of their own,
//    and so on, to produce a multilevel data structure, as shown in below figure.
	class NodeWithChild {
		int data;
		NodeWithChild next;
		NodeWithChild child;

		public NodeWithChild(int data) {
			this.data = data;
			this.next = null;
			this.child = null;
		}
	}

	public class FlattenLinkedList {
		void flattenList(NodeWithChild node) {
			/* Base case */
			if (node == null) {
				return;
			}
			NodeWithChild tmp = null;

			/* Find tail node of first level linked list */
			NodeWithChild tail = node;
			while (tail.next != null) {
				tail = tail.next;
			}

			// One by one traverse through all nodes of first level
			// linked list till we reach the tail node
			NodeWithChild cur = node;
			while (cur != tail) {
				// If current node has a child
				if (cur.child != null) {
					// then append the child at the end of current list
					tail.next = cur.child;

					// and update the tail to new last node
					tmp = cur.child;
					while (tmp.next != null) {
						tmp = tmp.next;
					}
					tail = tmp;
				}
				// Change current node
				cur = cur.next;
			}
		}
	}

//	https://leetcode.com/problems/reverse-nodes-in-k-group/
	public ListNode reverseKGroup(ListNode head, int k) {
		if (head == null || k == 1)
			return head;

		// Check if we have at least k nodes to reverse
		ListNode check = head;
		int count = 0;
		while (count < k && check != null) {
			check = check.next;
			count++;
		}

		// If less than k nodes, return head as-is
		if (count < k)
			return head;

		// Reverse first k nodes
		ListNode prev = null;
		ListNode curr = head;
		ListNode next = null;
		count = 0;

		while (count < k && curr != null) {
			next = curr.next;
			curr.next = prev;
			prev = curr;
			curr = next;
			count++;
		}

		// head is now the tail of reversed block
		// Recurse for remaining list starting at `curr`
		head.next = reverseKGroup(curr, k);

		return prev; // New head of the reversed block
	}

//	https://leetcode.com/problems/rotate-list/
	public ListNode rotateRight(ListNode head, int k) {
		if (head == null || head.next == null || k == 0)
			return head;

		// Step 1: Get length of list
		int size = getLength(head);
		k = k % size; // In case k > size

		if (k == 0)
			return head; // No rotation needed

		// Step 2: Find the (size - k)th node
		int stepsToNewHead = size - k;
		ListNode prev = null;
		ListNode current = head;
		for (int i = 0; i < stepsToNewHead; i++) {
			prev = current;
			current = current.next;
		}

		// Step 3: Do the rotation
		prev.next = null; // Cut the list
		ListNode newHead = current;

		// Step 4: Find tail of new list and connect it to old head
		ListNode tail = newHead;
		while (tail.next != null) {
			tail = tail.next;
		}
		tail.next = head;

		return newHead;
	}

	private int getLength(ListNode head) {
		int count = 0;
		ListNode current = head;
		while (current != null) {
			count++;
			current = current.next;
		}
		return count;
	}
}
