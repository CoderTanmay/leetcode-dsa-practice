package Trie;

import java.util.List;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// Test case
		Probs prob = new Probs();
//		System.out.println(prob.wordBreak2("leetcode", List.of("leet", "code")));
//		System.out.println(prob.wordBreak2("aaaaaaa", List.of("aaaa", "aaa")));
		String[] words = { "k", "ki", "kir", "kira", "kiran" };
		LongestWordWithAllPrefixes solution = new LongestWordWithAllPrefixes();
		String result = solution.longestWord(words);
		System.out.println("Longest word with all prefixes present: " + result);
	}

}
