package meta;

import java.util.*;

/*
https://leetcode.com/problems/accounts-merge/
 */

public class J017AccountMerge {
    public static class Solution1 {
        public List<List<String>> accountsMerge(List<List<String>> accounts) {
            Map<String, String> parent = new HashMap<>();
            Map<String, String> emailToName = new HashMap<>();

            int n = accounts.size();
            for(int i =0; i<n; i++) {
                String name = accounts.get(i).get(0);
                for(int j = 1; j<accounts.get(i).size(); j++) {
                    String email = accounts.get(i).get(j);
                    parent.putIfAbsent(email, email);
                    emailToName.put(email, name);
                    union(parent, accounts.get(i).get(1), email);
                }
            }

            Map<String, List<String>> parentEmailToMails = new HashMap<>();
            for(String email : parent.keySet()) {
                String parentEmail = find(parent, email);
                parentEmailToMails.putIfAbsent(parentEmail, new ArrayList<>());
                parentEmailToMails.get(parentEmail).add(email);
            }

            List<List<String>> answer = new ArrayList<>();
            for(String parentEmail : parentEmailToMails.keySet()) {
                List<String> temp = new ArrayList<>();
                String owner = emailToName.get(parentEmail);
                temp.add(owner);
                Collections.sort(parentEmailToMails.get(parentEmail));
                temp.addAll(parentEmailToMails.get(parentEmail));
                answer.add(temp);
            }
            return answer;
        }

        private String find(Map<String, String> parent, String x) {
            if(parent.get(x) != x)parent.put(x, find(parent, parent.get(x)));
            return parent.get(x);
        }
        private void union(Map<String, String> parent, String x, String y) {
            String xroot = find(parent, x);
            String yroot = find(parent, y);
            if(xroot != yroot) parent.put(yroot, xroot);

        }
    }
}
