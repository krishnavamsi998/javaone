package trie;

import java.util.*;

/*
https://leetcode.com/problems/concatenated-words/description/
 */
class ConcatenatedWordsRecursion {
    public List<String> findAllConcatenatedWordsInADict(String[] words) {
        Set<String> wordSet = new HashSet<>(Arrays.asList(words));
        Map<String, Boolean> memo = new HashMap<>();
        List<String> answer = new ArrayList<>();
        for(String s : words) {
            if(canForm(s, wordSet, memo)) {
                answer.add(s);
            }
        }

        return answer;
    }

    private boolean canForm(String s, Set<String> wordSet, Map<String, Boolean> memo) {
        if(memo.containsKey(s))return memo.get(s);
        // if(wordSet.contains(s)) { //this will always evaluate to true.
        //     memo.put(s, true); //the || condition in the if statement inside for loop is a genius way to avoid using flags
        //     return true;
        // }
        for(int i = 1; i<s.length(); i++) {
            String prefix = s.substring(0, i);
            String suffix = s.substring(i);

            if(wordSet.contains(prefix) && (wordSet.contains(suffix) || canForm(suffix, wordSet, memo)) ) {
                memo.put(s, true);
                return true;
            }
        }

        memo.put(s,false);
        return false;
    }
}

class ConcatenatedWordsDP {
    public List<String> findAllConcatenatedWordsInADict(String[] words) {
        Arrays.sort(words, (a,b) -> a.length() - b.length());
        Set<String> wordSet = new HashSet<>();
        List<String> answer = new ArrayList<>();
        for(String s : words) {
            if(canForm(s, wordSet)) {
                answer.add(s);
            }
            wordSet.add(s);
        }

        return answer;
    }

    private boolean canForm(String word, Set<String> wordSet) {
        boolean[] dp = new boolean[word.length() + 1];
        dp[0] = true;
        for(int i = 1; i<=word.length(); i++) {
            for(int j = 0; j<i; j++) {
                if(dp[j] && wordSet.contains(word.substring(j, i) )) {
                    dp[i] = true;
                    break;
                }
            }
        }

        return dp[word.length()];
    }
}

class ConcatenatedWordsTrie {
    private class TrieNode {
        TrieNode[] arr;
        boolean isEnd;

        TrieNode() {
            arr = new TrieNode[126];
            isEnd = false;
        }

        void insert(String s) {
            TrieNode node = this;
            for(char c : s.toCharArray()) {
                if(node.arr[c] == null) node.arr[c] = new TrieNode();
                node = node.arr[c];
            }
            node.isEnd = true;
        }
    }

    public List<String> findAllConcatenatedWordsInADict(String[] words) {
        TrieNode root = new TrieNode();
        for(String s : words) {
            root.insert(s);
        }

        List<String> answer = new ArrayList<>();
        for(String s : words) {
            if(canForm(root, s, 0, new HashMap<>())) {
                answer.add(s);
            }
        }

        return answer;

    }

    private boolean canForm(TrieNode root, String s, int index, Map<Integer, Boolean> memo) {
        if(memo.containsKey(index))return memo.get(index);
        TrieNode node = root;
        for(int i = index; i<s.length(); i++) {
            char ch = s.charAt(i);
            if(node.arr[ch] == null) {
                memo.put(index, false);
                return false;
            }
            node = node.arr[ch];
            if(node.isEnd) {
                if(i == s.length() - 1) {
                    memo.put(index, index != 0);
                    return index != 0;
                }
                else if(canForm(root, s, i + 1, memo)) {
                    memo.put(index, true);
                    return true;
                }
            }
        }
        memo.put(index, false);
        return false;
    }
}


