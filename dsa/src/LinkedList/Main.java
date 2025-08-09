package LinkedList;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Probs prob = new Probs();
//		prob.middleNode(getLL(new int[] { 1, 2, 3, 4, 5, 6 }));
//		prob.reverseList(getLL(new int[] { 1, 2, 3, 4, 5, 6 }));
//		prob.removeDuplicates(getLL(new int[] { 1, 2, 2, 2, 5, 6 }));
//		prob.reverseBetweenv2(getLL(new int[] { 3, 5 }), 1, 2);
//		prob.addOneToLL(getLL(new int[] { 9, 9, 9 }));
//		prob.reverse(getLL(new int[] { 1, 2, 3, 4, 5, 6, 7, 8 }), 3);
//		prob.deleteLast(getLL(new int[] { 1, 2, 3, 4, 5, 4, 4, 6 }), 4);
//		prob.mergeTwoLists(getLL(new int[] { -9, 3 }), getLL(new int[] { 5, 7 }));

//		RandomPointerProb rp = new RandomPointerProb();
//		rp.RandomPointercaller();
		prob.reverseKGroup(getLL(new int[] { 1, 2 }), 2);
	}

	static ListNode getLL(int[] arr) {
		ListNode head = new ListNode(arr[0]);
		ListNode prev = head;
		for (int i = 1; i < arr.length; i++) {
			ListNode next = new ListNode(arr[i]);
			prev.next = next;
			prev = next;
		}
		return head;
	}

}
