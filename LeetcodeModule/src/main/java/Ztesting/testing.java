package Ztesting;

import java.io.*;
import java.util.*;
import java.util.concurrent.Phaser;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;


public class testing {



    public static void main(String[] args) throws IOException {
        List<String> jsonMed = StringParsing.getJsonQuestions(1);
        List<String> strMed = StringParsing.getQuestions(1);
        List<String> common = new ArrayList<>();
//
//        for(String s : strMed) {
//            if(s.startsWith("4."))continue;
//            int lastIndex = s.lastIndexOf(" Med");
//            if(lastIndex == -1) {
//                System.out.println(s + "\n");
//                continue;
//            }
//            common.add(s.substring(0, lastIndex) );
//        }
//
//        StringParsing.printList(common);

        File file = new File("C:\\Users\\krish\\Downloads\\google6MonthMedium.txt");
        BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
        List<String> list = new ArrayList<>();
        String line = "";
        while((line = bufferedReader.readLine()) != null) {
            if(!line.contains(".")) {
                System.out.println(line);
                continue;
            }
            int num = Integer.parseInt(line.substring(0, line.indexOf('.')));
            list.add(line.substring(0, line.length() - 11));
        }

        StringParsing.printList(list);

//        List<String> uncommon = new ArrayList<>();
//        for(String s : strMed) {
//            int num = Integer.parseInt(s.substring(0, s.indexOf('.')));
//            if(map.containsKey(num)){
//                common.add(map.get(num));
//            } else {
//                uncommon.add(s);
//            }
//        }
//
//        StringParsing.printList(common);
//        StringParsing.printList(uncommon);

    }
}

class StringParsing {

    public static int comparePercentage(String a, String b) {
        String[] arr = a.split(" "), brr = b.split(" ");

        String s1 = arr[arr.length - 2], s2 = brr[brr.length-2];
        s1 = s1.substring(0, s1.length() - 1);
        s2 = s2.substring(0, s2.length() - 1);
        return Double.compare(Double.parseDouble(s2), Double.parseDouble(s1));
    }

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

    public static void googleQuestionSeggregator() throws IOException {
        File fileInput = new File("C:\\Users\\krish\\Downloads\\googleQuestions.txt");

        BufferedReader bufferedReader = new BufferedReader(new FileReader(fileInput));
        String line = "";
        int e = 0, m = 0, h =0, u =0;

        List<String> easy = new ArrayList<>(), medium = new ArrayList<>(), hard = new ArrayList<>();

        while((line = bufferedReader.readLine()) != null) {
            line = line.trim();
            if(line.endsWith("Med.")) {
                m++;
                medium.add(line);
            }
            else if(line.endsWith("Easy")) {
                e++;
                easy.add(line);
            }
            else if(line.endsWith("Hard")) {
                h++;
                hard.add(line);
            }
            else {
                u++;
                System.out.println(line);
            }
        }

        System.out.println("\n\n Easy: " + e + " Medium: " + m + " Hard: " + h + " unknown: " + u);

        bufferedReader.close();

        Collections.sort(medium, StringParsing::comparePercentage);
        Collections.sort(easy, StringParsing::comparePercentage);
        Collections.sort(hard, StringParsing::comparePercentage);
        File google6MonthMedium = new File("C:\\Users\\krish\\Downloads\\google6MonthMedium.md");
        File google6MonthHard = new File("C:\\Users\\krish\\Downloads\\google6MonthHard.md");
        File google6MonthEasy = new File("C:\\Users\\krish\\Downloads\\google6MonthEasy.md");
        if(!google6MonthMedium.exists()) google6MonthMedium.createNewFile();
        if(!google6MonthHard.exists()) google6MonthHard.createNewFile();
        if(!google6MonthEasy.exists()) google6MonthEasy.createNewFile();

        FileWriter writer = new FileWriter(google6MonthEasy);
        for(String s : easy)writer.write(s + "\n");
        writer.write("\ncount: " + e);
        writer.close();
        writer = new FileWriter(google6MonthMedium);
        for(String s : medium)writer.write(s + "\n");
        writer.write("\ncount: " + m);
        writer.close();
        writer = new FileWriter(google6MonthHard);
        for(String s : hard)writer.write(s + "\n");
        writer.write("\ncount: " + h);
        writer.close();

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

