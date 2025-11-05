package trie;

import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;


/*
https://leetcode.com/problems/prefix-and-suffix-search/description/
 */
class WordFilter1 {

    private class TrieNode {
        HashMap<Character, TrieNode> children;
        HashSet<Integer> indices;

        TrieNode() {
            children = new HashMap<>();
            indices = new HashSet<>();
        }

        void insert(String s, int index) {
            TrieNode node = this;
            for(char c : s.toCharArray()) {
                node.indices.add(index);
                node.children.putIfAbsent(c, new TrieNode());
                node = node.children.get(c);
            }

            node.indices.add(index);
        }

        Set<Integer> search(String s) {
            TrieNode node = this;
            for(char c : s.toCharArray()) {
                if(!node.children.containsKey(c))return Collections.emptySet();
                node = node.children.get(c);
            }
            return node.indices;
        }
    }

    private TrieNode prefixTrie, suffixTrie;
    public WordFilter1(String[] words) {
        prefixTrie = new TrieNode();
        suffixTrie = new TrieNode();
        for(int i = 0; i<words.length; i++) {
            prefixTrie.insert(words[i], i);
            suffixTrie.insert(new StringBuilder(words[i]).reverse().toString(), i);
        }
    }

    public int f(String pref, String suff) {
        Set<Integer> prefixIndices = prefixTrie.search(pref), suffixIndices = suffixTrie.search(new StringBuilder(suff).reverse().toString());
        int maxIndex = -1;
        for(int i : prefixIndices) {
            if(suffixIndices.contains(i)) {
                maxIndex = Math.max(maxIndex, i);
            }
        }

        return maxIndex;
    }
}


class WordFilter2 {
    HashMap<String, Integer> map;

    public WordFilter2(String[] words) {
        map = new HashMap<>();
        for(int k = 0; k<words.length; k++) {
            String word = words[k];
            int len = word.length();
            for(int i = 0; i<=len; i++) {
                String prefix = word.substring(0, i);
                for(int j = 0; j<=len; j++) {
                    String suffix = word.substring(len - j);
                    map.put(prefix + "#" + suffix, k);
                }
            }
        }
    }

    public int f(String pref, String suff) {
        return map.getOrDefault(pref + "#" + suff, -1);
    }
}