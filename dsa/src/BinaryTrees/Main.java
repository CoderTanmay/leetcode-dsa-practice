package BinaryTrees;

public class Main {
	static int maxLevel = 0;

	public static void main(String[] args) {
		bfsCallerFunctions();
		dfsCallerFunctions();
		BSTProbs bst = new BSTProbs();
		bst.maxSumBST(getTree4());
	}

	@SuppressWarnings("unused")
	private static void dfsCallerFunctions() {
		// TODO Auto-generated method stub
		Probs prob = new Probs();
		prob.deepestLeavesSum(getTree8());
//		prob.buildTree(new int[] { 3, 9, 20, 15, 7 }, new int[] { 9, 3, 15, 20, 7 });
//		prob.buildPostTree(new int[] { 9, 15, 7, 20, 3 }, new int[] { 9, 3, 15, 20, 7 });
//		TreeNode root = getTree3();
//		prob.distanceK(root, root.left, 2);
	}

	static void bfsCallerFunctions() {
		@SuppressWarnings("unused")
		BFSProbs probs = new BFSProbs();
//		probs.bfsCaller(getTree());
//		probs.bfsAvgValAtEachLevel(getTree());
//		probs.bfsConnectLevelNodes(getTree2());
//		probs.bfsTraversalZigZag(getTree2());
//		probs.printLeftView(getTree2());

	}

	static TreeNode getTree8() {
		TreeNode root = new TreeNode(1);
		root.left = new TreeNode(2);
		root.right = new TreeNode(3);
		root.left.left = new TreeNode(4);
		root.left.right = new TreeNode(5);
		root.right.right = new TreeNode(6);
		root.left.left.left = new TreeNode(7);
		root.right.right.right = new TreeNode(8);
		return root;
	}

	static TreeNode getTree() {
		TreeNode root = new TreeNode(3);
		TreeNode root9 = new TreeNode(9);
		TreeNode root20 = new TreeNode(20);
		TreeNode root15 = new TreeNode(15);
		TreeNode root7 = new TreeNode(7);
		root.left = root9;
		root.right = root20;
		root20.left = root15;
		root20.right = root7;
		return root;
	}

	static TreeNode getTree2() {
		TreeNode root = new TreeNode(1);
		TreeNode root2 = new TreeNode(2);
		TreeNode root3 = new TreeNode(3);
		TreeNode root7 = new TreeNode(7);
		TreeNode root6 = new TreeNode(6);
		TreeNode root5 = new TreeNode(5);
		TreeNode root4 = new TreeNode(4);
		root.left = root2;
		root.right = root3;
		root2.left = root7;
		root2.right = root6;
		root3.left = root5;
		root3.right = root4;
		return root;
	}

	static TreeNode getTree3() {
		TreeNode root = new TreeNode(3);
		root.left = new TreeNode(5);
		root.right = new TreeNode(1);
		root.left.left = new TreeNode(6);
		root.left.right = new TreeNode(2);
		root.left.right.left = new TreeNode(7);
		root.left.right.right = new TreeNode(4);

		root.right.left = new TreeNode(0);
		root.right.right = new TreeNode(8);

		return root;
	}

	static TreeNode getTree4() {
		TreeNode root = new TreeNode(1);
		root.left = new TreeNode(4);
		root.right = new TreeNode(3);

		root.left.left = new TreeNode(2);
		root.left.right = new TreeNode(4);

		root.right.left = new TreeNode(2);
		root.right.right = new TreeNode(5);

		root.right.right.left = new TreeNode(4);
		root.right.right.right = new TreeNode(6);
		return root;
	}

}
