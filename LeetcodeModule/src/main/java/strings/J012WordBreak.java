package strings;

import java.util.List;

/*
https://leetcode.com/problems/word-break/
 */

public class J012WordBreak {
    public static class Solution1 {
        private static class Trie {
            Trie[] arr;
            boolean hasWord;
            Trie () {
                arr = new Trie[26];
                hasWord = false;
            }

            void insert(String s, int i) {
                if(i == s.length()) {
                    this.hasWord = true;
                    return;
                }
                int index = s.charAt(i) - 'a';
                if(arr[index] == null) arr[index] = new Trie();
                arr[index].insert(s, i + 1);
                return;
            }

            boolean find(String s, int i) {
                if(i == s.length()) {
                    return this.hasWord;
                }
                int index = s.charAt(i) - 'a';
                if(arr[index] == null)return false;
                return arr[index].find(s, i + 1);
            }
        }

        public boolean wordBreak(String s, List<String> wordDict) {
            int maxLen = 0;
            Trie trie = new Trie();
            for(String word : wordDict) {
                trie.insert(word,0);
                maxLen = Math.max(maxLen, word.length());
            }

            char[] charArr = s.toCharArray();
            boolean[] dp = new boolean[s.length() + 1];
            int n =s.length();
            dp[n] = true;

            for(int i = n-1; i>=0; i--) {
                int end = Math.min(i + maxLen,n);
                Trie node = trie;
                for(int j = i; j<end; j++) {
                    int index = charArr[j] - 'a';
                    if(node.arr[index] == null) {
                        dp[i] = false;
                        break;
                    } else {
                        node = node.arr[index];
                        if(node.hasWord && dp[j + 1] == true) {
                            dp[i] = true;
                            break;
                        }
                    }
                }
            }

            return dp[0];
        }
    }
}
