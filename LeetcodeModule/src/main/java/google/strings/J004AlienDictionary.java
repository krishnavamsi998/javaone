package google.strings;

import java.util.*;

public class J004AlienDictionary {
    public String findOrder(String[] words) {
        Map<Character, Set<Character>> adjList = new HashMap<>();
        Map<Character, Integer> inDegree = new HashMap<>();

        for(String s : words) {
            for(char c : s.toCharArray()) {
                adjList.putIfAbsent(c, new HashSet<>());
                inDegree.putIfAbsent(c, 0);
            }
        }

        for(int i = 0; i<words.length - 1; i++) {
            String w1 = words[i], w2 = words[i + 1];
            int minLen = Math.min(w1.length(), w2.length());

            boolean flag = false;
            for(int j = 0; j<minLen; j++) {
                char c1 = w1.charAt(j), c2= w2.charAt(j);
                if(c1 != c2) {
                    if(!adjList.get(c1).contains(c2)) {
                        adjList.get(c1).add(c2);
                        inDegree.put(c2, inDegree.get(c2) + 1);
                    }
                    flag = true;
                    break;
                }

            }

            if(!flag && w1.length() > w2.length())return "";
        }

        return khan(adjList, inDegree);
    }

    private String khan(Map<Character, Set<Character>> adjList, Map<Character, Integer> inDegree) {
        Queue<Character> q = new ArrayDeque<>();
        for(char c : inDegree.keySet()) {
            if(inDegree.get(c) == 0)q.add(c);
        }
        StringBuilder sb = new StringBuilder();
        while(!q.isEmpty()) {
            char c = q.poll();
            sb.append(c);
            for(char child : adjList.get(c)) {
                inDegree.put(child, inDegree.get(child) - 1);
                if(inDegree.get(child) == 0) {
                    q.add(child);
                }
            }
        }

        return sb.length() == adjList.size()? sb.toString() : "";
    }
}
