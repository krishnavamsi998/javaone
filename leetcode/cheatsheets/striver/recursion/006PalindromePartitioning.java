import java.util.ArrayList;
import java.util.List;


/*
https://leetcode.com/problems/palindrome-partitioning/
*/


class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>> answer = new ArrayList<>();
        List<String> temp = new ArrayList<>();
        rec(s, 0, temp, answer);
        return answer;
    }

    private void rec(String s, int i, List<String> temp, List<List<String>> answer) {
        if(i == s.length()) {
            answer.add(new ArrayList<>(temp));
            return;
        }

        for(int j = i; j<s.length(); j++) {
            if(isPalindrome(s, i, j)) {
                temp.add(s.substring(i, j + 1));
                rec(s, j + 1, temp, answer);
                temp.removeLast();
            }
        }
    }

    private boolean isPalindrome(String s, int i, int j) {
        while(i<j) {
            if(s.charAt(i++) != s.charAt(j--))return false;
        }
        return true;
    }
}