package strings;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/*
https://www.geeksforgeeks.org/dsa/group-shifted-string/
 */

public class J011GroupShiftedStrings {
    public static class Solution1 {
        public List<List<String>> groupStrings(String[] strings) {
            Map<String, List<String>> map = new HashMap<>();

            for (String s : strings) {
                String key = buildKey(s);
                map.computeIfAbsent(key, k -> new ArrayList<>()).add(s);
            }

            return new ArrayList<>(map.values());
        }

        private String buildKey(String s) {
            if (s.length() == 1) return "single";

            StringBuilder sb = new StringBuilder();

            for (int i = 1; i < s.length(); i++) {
                int diff = (s.charAt(i) - s.charAt(i - 1) + 26) % 26;
                sb.append(diff).append('#');
            }

            return sb.toString();
        }

    }
}
