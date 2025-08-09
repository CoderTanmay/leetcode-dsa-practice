package lruCache;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}

class LRUCache {
	int listSize = 0;
	int capacity = 0;
	HashMap<Integer, Node> map = new HashMap<>();
	List<Node> list = new LinkedList<>();
	// Head wil contain recently touched node
	Node head;
	// Tail will contain least recently touched node
	Node tail;

	public LRUCache(int capacity) {
		this.capacity = capacity;
	}

	public int get(int key) {
		if (map.containsKey(key)) {
			Node searchedNode = map.get(key);
            if(searchedNode == tail){
                //Update tail
                tail.prev = tail;
                tail.next = null;
            }
			// Remove searchNode ref as its accessed recently,it will be the new head node
			searchedNode.prev.next = searchedNode.next;
			searchedNode.prev = null;
			searchedNode.next = this.head;
			this.head = searchedNode;
			return map.get(key).data;
		} else {
			return -1;
		}
	}

	public void put(int key, int value) {
		Node cur = new Node(null, null, value);
		if (this.head != null) {
			cur.next = this.head;
			this.head.prev = cur;
		}
        else
            //initialize tail node
            this.tail = cur;
		this.head = cur;
		listSize++;
		// Check if capacity is not overflowing
		// If yes -> remove tail node to make way for incoming node
		if (listSize == this.capacity) {
			Node prev = tail.prev;
			tail.prev.next = null;
			this.tail = prev;
		}
		map.put(key, cur);
	}
}

class Node {
	Node prev;
	Node next;
	int data;

	public Node(Node prev, Node next, int data) {
		this.prev = prev;
		this.next = next;
		this.data = data;
	}
}
