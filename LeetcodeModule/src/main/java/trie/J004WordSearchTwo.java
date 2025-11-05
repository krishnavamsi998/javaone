package trie;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


/*
https://leetcode.com/problems/word-search-ii/
 */
class WordSearchTwo {
    private class TrieNode {
        Map<Character, TrieNode> children;
        String word;

        TrieNode() {
            this.children = new HashMap<>();
            word = null;
        }

        void insert(String s) {
            TrieNode node = this;
            for(char c : s.toCharArray()) {
                node.children.putIfAbsent(c, new TrieNode());
                node = node.children.get(c);
            }
            node.word = s;
            return;
        }

    }

    public List<String> findWords(char[][] board, String[] words) {
        TrieNode root = new TrieNode();
        for(String s : words)root.insert(s);
        List<String> answer = new ArrayList<>();
        int m = board.length, n = board[0].length;
        for(int i = 0; i<m; i++) {
            for(int j = 0; j<n; j++) {
                dfs(i, j, board, root, answer);
            }
        }
        return answer;
    }

    private void dfs(int i, int j, char[][] board, TrieNode root, List<String> answer) {
        if(i <0 || j<0 || i>=board.length || j>= board[0].length || board[i][j] == '#')return;

        char ch = board[i][j];
        if(!root.children.containsKey(ch))return;
        TrieNode child = root.children.get(ch);

        if(child.word != null) {
            answer.add(child.word);
            child.word = null; //dedupe - you can use Set<String> as well.
        }

        board[i][j] = '#';
        dfs(i + 1, j, board, child, answer);
        dfs(i - 1, j, board, child, answer);
        dfs(i, j + 1, board, child, answer);
        dfs(i, j - 1, board, child, answer);
        board[i][j] = ch;
    }
}
