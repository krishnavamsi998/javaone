package graphs.topologicalsort;

import java.util.*;

/*
https://leetcode.com/problems/find-all-possible-recipes-from-given-supplies/?envType=problem-list-v2&envId=topological-sort
 */
public class J004AllPossibleRecipes {
    public List<String> findAllRecipes(String[] recipes, List<List<String>> ingredients, String[] supplies) {
        Map<String, List<String>> map = new HashMap<>();
        Map<String, Integer> indegree = new HashMap<>();
        for(int i = 0; i<recipes.length; i++) {
            map.putIfAbsent(recipes[i], new ArrayList<>());
            for(String ingredient : ingredients.get(i)) {
                map.putIfAbsent(ingredient, new ArrayList<>());
                map.get(ingredient).add(recipes[i]);
                indegree.putIfAbsent(recipes[i], 0);
                indegree.put(recipes[i], indegree.get(recipes[i]) + 1);
            }
        }



        Queue<String> q = new ArrayDeque<>(List.of(supplies));
        List<String> answer = new ArrayList<>();
        while(!q.isEmpty()) {
            String node = q.poll();
            if(!map.containsKey(node))continue;
            for(String child : map.get(node)) {
                indegree.put(child, indegree.get(child) - 1);
                if(indegree.get(child) == 0) {
                    q.add(child);
                    answer.add(child);
                }
            }
        }

        return answer;
    }
}
