package Ztesting;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.StringReader;
import java.util.*;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;


public class testing {


    public int maxWidthRamp(int[] nums) {
        int n = nums.length;
        List<Integer> stk = new ArrayList<>();
        Map<Integer, Integer> map = new HashMap<>();
        map.entrySet()
        int ramp = 0;
        for(int i = 0; i<n; i++ ) {
            if(stk.isEmpty() || stk.getLast() > nums[i]) stk.add(i);
            int ind = bs(stk, 0, stk.size() - 1, nums[i]);
            ramp = Math.max(ramp, i - ind + 1);
        }
        return ramp;
    }

    private int bs(List<Integer> arr, int l, int r, int find) {
        while(l <= r) {
            int mid = (l + r)/2;
            if(arr.get(mid) <= find) r = mid - 1;
            else l = mid + 1;
        }

        return l;
    }
    public static void main(String[] args) throws IOException {
        List<String> jsonMed = StringParing.getJsonQuestions(1);
        List<String> strMed = StringParing.getQuestions(1);
        List<String> common = new ArrayList<>();

        for(String s : strMed) {
            if(s.startsWith("4."))continue;
            int lastIndex = s.lastIndexOf(" Med");
            if(lastIndex == -1) {
                System.out.println(s + "\n");
                continue;
            }
            common.add(s.substring(0, lastIndex) );
        }

        StringParing.printList(common);
//        for(String a : jsonMed) {
//            String prefix = a.substring(0, a.indexOf('.'));
//            for(String s2 : strMed) {
//                if(s2.startsWith(prefix)) {
//                    common.add(s2);
//                    break;
//                }
//
//            }
//        }
//
//        Collections.sort(common, (a,b) -> {
//            String s1 = a.substring(0, a.indexOf('.'));
//            String s2 = b.substring(0, b.indexOf('.'));
//            return Integer.compare(Integer.parseInt(s1), Integer.parseInt(s2));
//        });
//
//        StringParing.printList(common);

    }
}

class StringParing {

    public static List<String> getJsonQuestions(int flag) throws IOException {
        ObjectMapper objectMapper = new ObjectMapper();
        List<Problem> problems = objectMapper.readValue(Values.jsonInput, new TypeReference<List<Problem>>() {
        });

        List<String> easy = new ArrayList<>(), med = new ArrayList<>(), hard = new ArrayList<>(), uk = new ArrayList<>();
        for(Problem each : problems) {
            if(each.getDifficulty().equals("easy")) {
                easy.add(each.getName());
            }
            else if(each.getDifficulty().equals("medium")) {
                med.add(each.getName());
            }
            else if(each.getDifficulty().equals("hard")) {
                hard.add(each.getName());
            } else {
                uk.add(each.getName());
            }
        }
        if(flag == 0)return easy;
        if(flag == 1)return med;
        if(flag == 2)return hard;
        if(flag == 3)return uk;
        return null;
    }
    public static List<String> getQuestions(int flag) throws IOException {


        BufferedReader br = new BufferedReader(new StringReader(Values.str));
        List<String> easy = new ArrayList<>(), med = new ArrayList<>(), hard = new ArrayList<>(), unknown = new ArrayList<>();
        String line = "";
        while((line = br.readLine()) != null) {
            if(!line.trim().isEmpty()) {
                if(line.contains("Med")) med.add(line);
                else if(line.contains("Easy")) easy.add(line);
                else if(line.contains("Hard"))hard.add(line);
                else unknown.add(line);
            }
        }

        Collections.sort(easy, (a, b) -> {
            String s1 = a.substring(0, a.indexOf('.'));
            String s2 = b.substring(0, b.indexOf('.'));
            return Integer.compare(Integer.parseInt(s1), Integer.parseInt(s2));
        });
        Collections.sort(med, (a, b) -> {
            String s1 = a.substring(0, a.indexOf('.'));
            String s2 = b.substring(0, b.indexOf('.'));
            return Integer.compare(Integer.parseInt(s1), Integer.parseInt(s2));
        });
        Collections.sort(hard, (a, b) -> {
            String s1 = a.substring(0, a.indexOf('.'));
            String s2 = b.substring(0, b.indexOf('.'));
            return Integer.compare(Integer.parseInt(s1), Integer.parseInt(s2));
        });

        if(flag == 0)return easy;
        if(flag == 1)return med;
        if(flag == 2)return hard;
        if(flag == 3)return unknown;
        return null;

    }

    public static void printList(List<String> ...lists) {
        for(List<String> each : lists) {
            System.out.println("count: " + each.size());
            for(String s : each) System.out.println(s);
            System.out.println("count: " + each.size());
            System.out.println();
            System.out.println();
        }
    }
}

class Links {
    private String leetcode;
    private String lintcode;

    public String getLeetcode() { return leetcode; }
    public void setLeetcode(String leetcode) { this.leetcode = leetcode; }

    public String getLintcode() { return lintcode; }
    public void setLintcode(String lintcode) { this.lintcode = lintcode; }
}

class Problem {
    private String name;
    private Links links;
    private String difficulty;
    private boolean premium;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Links getLinks() { return links; }
    public void setLinks(Links links) { this.links = links; }

    public String getDifficulty() { return difficulty; }
    public void setDifficulty(String difficulty) { this.difficulty = difficulty; }

    public boolean isPremium() { return premium; }
    public void setPremium(boolean premium) { this.premium = premium; }
}

