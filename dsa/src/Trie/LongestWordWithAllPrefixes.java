package Trie;

public class LongestWordWithAllPrefixes {

    // Trie node class
    static class Trie {
        Trie[] children = new Trie[128]; // Supports all ASCII characters
        boolean isWord; // Marks the end of a valid word
    }

    // Main class variables
    Trie root = new Trie(); // Root of the Trie
    String res = "";        // Final result to store longest valid word


    // Function to find the longest word such that all its prefixes are in the Trie
    public String longestWord(String[] words) {
        for (String word : words) {
            addWord(word); // Add all words to the Trie
        }

        for (String word : words) {
            searchPrefix(word); // Check each word if all its prefixes exist
        }

        return res;
    }

    // Function to insert a word into the Trie
    private void addWord(String word) {
        Trie cur = root;
        for (char c : word.toCharArray()) {
            if (cur.children[c] == null) {
                cur.children[c] = new Trie(); // Create new node if not present
            }
            cur = cur.children[c];
        }
        cur.isWord = true; // Mark end of word
    }

    // Function to check if all prefixes of the word are in the Trie
    private void searchPrefix(String word) {
        Trie cur = root;
        for (char c : word.toCharArray()) {
            cur = cur.children[c];
            if (!cur.isWord) {
                return; // As soon as a prefix is missing, stop
            }
        }

        // If all prefixes exist, check if it's better than current result
        if (res.length() < word.length() || 
            (res.length() == word.length() && res.compareTo(word) > 0)) {
            res = word;
        }
    }
}
