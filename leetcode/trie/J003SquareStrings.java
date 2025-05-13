package trie;

import java.util.ArrayList;
import java.util.List;

/*
https://leetcode.ca/all/425.html
 */
class SquareStrings {
    class TrieNode {
        TrieNode[] children = new TrieNode[26];
        List<String> startsWith = new ArrayList<>();
    }

    class Trie {
        TrieNode root = new TrieNode();

        public void insert(String word) {
            TrieNode node = root;
            for (char c : word.toCharArray()) {
                int i = c - 'a';
                if (node.children[i] == null)
                    node.children[i] = new TrieNode();
                node = node.children[i];
                node.startsWith.add(word);
            }
        }

        public List<String> findWordsWithPrefix(String prefix) {
            TrieNode node = root;
            for (char c : prefix.toCharArray()) {
                int i = c - 'a';
                if (node.children[i] == null) return new ArrayList<>();
                node = node.children[i];
            }
            return node.startsWith;
        }
    }

    private List<List<String>> results = new ArrayList<>();
    private int N;
    private Trie trie;

    public List<List<String>> wordSquares(String[] words) {
        if (words == null || words.length == 0) return results;
        N = words[0].length();
        trie = new Trie();

        for (String word : words) {
            trie.insert(word);
        }

        for (String word : words) {
            List<String> square = new ArrayList<>();
            square.add(word);
            backtrack(1, square);
        }

        return results;
    }

    private void backtrack(int step, List<String> square) {
        if (step == N) {
            results.add(new ArrayList<>(square));
            return;
        }

        // Build the prefix for the current column
        StringBuilder prefix = new StringBuilder();
        for (String word : square) {
            prefix.append(word.charAt(step));
        }

        for (String candidate : trie.findWordsWithPrefix(prefix.toString())) {
            square.add(candidate);
            backtrack(step + 1, square);
            square.remove(square.size() - 1);
        }
    }
}
