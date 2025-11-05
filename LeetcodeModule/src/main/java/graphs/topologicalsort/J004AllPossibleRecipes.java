package graphs.topologicalsort;

import java.util.*;

/*
https://leetcode.com/problems/find-all-possible-recipes-from-given-supplies/?envType=problem-list-v2&envId=topological-sort
 */
public class J004AllPossibleRecipes {
    public List<String> findAllRecipes(String[] recipes, List<List<String>> ingredients, String[] supplies) {
        Map<String, List<String>> adjList = new HashMap<>();
        Map<String, Integer> indegree = new HashMap<>();
        for(int i =0 ; i<recipes.length; i++) {
            for(String ingredient : ingredients.get(i)) {
                adjList.computeIfAbsent(ingredient, k -> new ArrayList<>()).add(recipes[i]);
                indegree.put(recipes[i], indegree.getOrDefault(recipes[i], 0) + 1);
            }
        }

        Queue<String> dq = new ArrayDeque<>(List.of(supplies));
        List<String> answer = new ArrayList<>();
        while(!dq.isEmpty()) {
            String node = dq.poll();
            if(!adjList.containsKey(node))continue; //needed because what if the supplies is not used at all?
            for(String child : adjList.get(node)) {
                indegree.put(child, indegree.get(child) - 1);
                if(indegree.get(child) == 0) {
                    dq.add(child);
                    answer.add(child);
                }
            }
        }

        return answer;
    }
}
