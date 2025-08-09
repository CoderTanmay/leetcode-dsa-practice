package Stack_Queue;

import java.util.Deque;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class QProbs {

//1.	Implement Queue using Stack Data Structure.
	class MyQueue {
		Stack<Integer> st;
		Stack<Integer> aux;

		public MyQueue() {
			st = new Stack<>();
			aux = new Stack<>();
		}

		public void push(int x) {
			// if aux has any elements
			while (!aux.isEmpty()) {
				st.push(aux.pop());
			}
			st.push(x);
		}

		public int pop() {
			while (!st.isEmpty()) {
				aux.push(st.pop());
			}
			return aux.pop();
		}

		public int peek() {
			while (!st.isEmpty()) {
				aux.push(st.pop());
			}
			return aux.peek();
		}

		public boolean empty() {
			return st.isEmpty() && aux.isEmpty();
		}
	}

//2. Given a stream of integers and a window size, calculate the moving average of all integers 
//	in the sliding window.
//Implement the MovingAverage class:
//MovingAverage(int size): Initializes the object with the size of the window size.
//double next(int val): Returns the moving average of the last size values of the stream.

//Input
//["MovingAverage", "next", "next", "next", "next"]
//[[3], [1], [10], [3], [5]]
//Output
//[null, 1.0, 5.5, 4.66667, 6.0]

	class MovingAverage {
		int windowSize = 0;
		Queue<Integer> queue = new LinkedList<>();
		int sum = 0;

		public MovingAverage(int size) {
			windowSize = size;
		}

		double next(int val) {
			if (queue.size() <= windowSize) {
				sum += val;
			} else {
				// If windowsize has reached and we need to add the new element
				// We poll the first element.
				// Add the new element , and return the average
				sum = sum - queue.poll() + val;
			}
			return (double) sum / queue.size();
		}
	}

	public int[] maxSlidingWindow(int[] nums, int k) {

// Create a Double Ended Queue, Qi
// that will store indexes of array elements
// The queue will store indexes of
// useful elements in every window and it will
// maintain decreasing order of values
// from front to rear in Qi, i.e.,
// arr[Qi.front[]] to arr[Qi.rear()]
// are sorted in decreasing order
		Deque<Integer> dq = new LinkedList<>();
		int result[] = new int[nums.length - k + 1];
		int idx = 0;
		dq.addFirst(0);
		/*
		 * Process first k (or first window) elements of array
		 */
		for (int i = 1; i < k; i++) {
			// For every element, the previous
			// smaller elements are useless so
			// remove them from Qi
			while (!dq.isEmpty() && nums[dq.getLast()] < nums[i])
				// Remove from rear
				dq.removeLast();
			// Add new element at rear of queue
			dq.addLast(i);
		}
		result[idx++] = nums[dq.getFirst()];

		for (int i = k; i < nums.length; i++) {
			// The element at the front of the
			// queue is the largest element of
			// previous window, so print it
			System.out.print(nums[dq.peek()] + " ");
			// out of window
			// Remove the elements which
			// are out of this window
			if (dq.getFirst() <= i - k)
				dq.removeFirst();
			// Remove all elements smaller
			// than the currently
			// being added element (remove
			// useless elements)
			while (!dq.isEmpty() && nums[dq.getLast()] < nums[i])
				dq.removeLast();
			// Add current element at the rear of Qi
			dq.addLast(i);

//			if (dq.isEmpty())
//				dq.addFirst(i);
			// Print the maximum element of last window
			System.out.print(nums[dq.peek()]);
			result[idx++] = nums[dq.getFirst()];
		}
		return result;
	}

}
