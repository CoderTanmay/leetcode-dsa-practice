package Stack_Queue;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Probs prob = new Probs();
//		prob.removeDuplicates("abbaca");
//		prob.decodeString("3[a2[c]]");
//		prob.nextGreaterElementI(new int[] { 4, 1, 2 }, new int[] { 1, 3, 4, 2 });
////		prob.nextGreaterElements(new int[] { 4, 5, 2, 25 });
//		int[][] intervals = {
//	            {1, 3},
//	            {2, 6},
//	            {8, 10},
//	            {15, 18}
//	        };
//		prob.merge_usingStack(intervals);

//		prob.backspaceCompare("xywrrmp", "xywrrmu#p");

		QProbs qp = new QProbs();
//		nums = [1,3,-1,-3,5,3,6,7], k = 3
		qp.maxSlidingWindow(new int[] { 9, 10, 9, -7, -4, -8, 2, -6 }, 5);

	}

}
