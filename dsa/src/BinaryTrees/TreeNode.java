package BinaryTrees;

public class TreeNode {

	int val;
	TreeNode left;
	TreeNode right;
	TreeNode next;

	public TreeNode(TreeNode left, int value, TreeNode right) {
		super();
		this.val = value;
		this.left = left;
		this.right = right;
	}

	public TreeNode(int val) {
		super();
		this.val = val;
	}

	public TreeNode() {
	}

	public int getValue() {
		return val;
	}

	public void setValue(int value) {
		this.val = value;
	}

	public TreeNode getLeft() {
		return left;
	}

	public void setLeft(TreeNode left) {
		this.left = left;
	}

	public TreeNode getRight() {
		return right;
	}

	public void setRight(TreeNode right) {
		this.right = right;
	}

	public int getVal() {
		return val;
	}

	public void setVal(int val) {
		this.val = val;
	}

	public TreeNode getNext() {
		return next;
	}

	public void setNext(TreeNode next) {
		this.next = next;
	}

	@Override
	public String toString() {
		return "[value=" + val + ", left=" + left + ", right=" + right + "]";
	}

}
