package Trie;

import java.util.HashSet;
import java.util.List;

public class Trie {

	// Alphabet size (# of symbols)
	static final int ALPHABET_SIZE = 26;
	TrieNode root = new TrieNode();

	// trie node
	static class TrieNode {
		TrieNode[] children = new TrieNode[ALPHABET_SIZE];

		// isEndOfWord is true if the node represents
		// end of a word
		boolean isEndOfWord;
		// variable for wordbreak prob
		boolean visited;

//		TrieNode() {
//			isEndOfWord = false;
//			for (int i = 0; i < ALPHABET_SIZE; i++) {
//				children[i] = null;
//			}
//		}
	}

	// If not present, inserts key into trie
	// If the key is prefix of trie node,
	// just marks leaf node
	void insert(String key) {
		int level;
		int length = key.length();
		int index;

		TrieNode pCrawl = root;

		for (level = 0; level < length; level++) {
			index = key.charAt(level) - 'a';
			if (pCrawl.children[index] == null) {
				pCrawl.children[index] = new TrieNode();
			}

			pCrawl = pCrawl.children[index];
		}

		// mark last node as leaf
		pCrawl.isEndOfWord = true;
	}

	// Returns true if key presents in trie, else false
	boolean search(String key) {
		int level;
		int length = key.length();
		int index;
		TrieNode pCrawl = root;

		for (level = 0; level < length; level++) {
			index = key.charAt(level) - 'a';

			if (pCrawl.children[index] == null) {
				return false;
			}

			pCrawl = pCrawl.children[index];
		}

		return (pCrawl.isEndOfWord);
	}

	boolean search_wordBreak(String key) {
		int level;
		int length = key.length();
		int index;
		TrieNode pCrawl = root;

		if (length == 0)
			return true;
		for (level = 0; level < length; level++) {
			index = key.charAt(level) - 'a';

			if (pCrawl.children[index] == null) {
				return false;
			}
			pCrawl = pCrawl.children[index];
			if (pCrawl.isEndOfWord) {
				return search_wordBreak(key.substring(level + 1, length));
			}
		}

		return pCrawl.isEndOfWord;
	}

	
}
