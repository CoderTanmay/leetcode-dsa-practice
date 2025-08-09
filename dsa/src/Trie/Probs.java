package Trie;

import java.util.HashSet;
import java.util.List;

public class Probs {
	public void implementTrie() {
		Trie trie = new Trie();

		trie.insert("hello");
		trie.insert("world");

		System.out.println(trie.search("hello")); // Output: true
		System.out.println(trie.search("world")); // Output: true
		System.out.println(trie.search("helloworld")); // Output: false
	}
//    3. Given a string s and a dictionary of strings wordDict, return true if s can be segmented into a space-separated sequence of one or more dictionary words.
//Note that the same word in the dictionary may be reused multiple times in the segmentation.
//
//
//Input: s = "applepenapple", wordDict = ["apple","pen"]
//Output: true
//Explanation: Return true because "applepenapple" can be segmented as "apple pen apple".
//Note that you are allowed to reuse a dictionary word.
//
//Input: s = "catsandog", wordDict = ["cats","dog","sand","and","cat"]
//Output: false

	public boolean wordBreak(String s, List<String> wordDict) {
		Trie trie = new Trie();
		// Building trie
		for (String str : wordDict)
			trie.insert(str);

		return trie.search_wordBreak(s);
	}

	public boolean wordBreak2(String s, List<String> wordDict) {
		HashSet<String> set = new HashSet<>();
		for (String str : wordDict)
			set.add(str);

		int startIdx = 0;
		for (int endIdx = 1; endIdx <= s.length(); endIdx++) {
			String str = s.substring(startIdx, endIdx);
			if (set.contains(str))
				startIdx = endIdx;
		}
		return startIdx == s.length();

	}
}
