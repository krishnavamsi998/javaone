package Ztesting;

import java.io.*;
import java.util.*;

public class PureTesting {
    public static void main(String[] args) throws InterruptedException, IOException {

        String s = "root/";
        for(String ss : s.split("/")) {
            System.out.println(ss + "    size: " + ss.length());
        }
//        File file = new File("/home/krishna-vamsi/coding/javaone/LeetcodeModule/src/main/java/Ztesting/chessRishika.html");
//        BufferedReader reader = new BufferedReader(new FileReader(file));
//
//        List<String> arr = new ArrayList<>();
//        String ss;
//        while( (ss = reader.readLine()) != null) {
//            if(ss.equals("[") || ss.equals("]") || ss.isEmpty())continue;
//            arr.add(ss.substring(1, ss.length()-2));
//        }
//
//
//        Map<String, Integer> map = new TreeMap<>();
//        for(String s : arr) {
//            map.put(s, map.getOrDefault(s, 0) + 1);
//        }
//
//        List<Person> list = new ArrayList<>();
//
//        System.out.println("Number of people: " + map.size() + "\n\n");
//
//        for(String key : map.keySet()) {
//            Person person = new Person(key, map.get(key));
//            list.add(person);
//        }
//        Collections.sort(list, Comparator.comparingInt(a -> a.count));
//
//        for(Person person : list) {
//            System.out.println(person.name + " = " + person.count);
//        }

    }

    private static class Person {
        String name;
        int count;
        Person(String name, int count) {
            this.name = name;
            this.count = count;
        }
    }

    private static void method() {
        TreeMap<Integer, String> map = new TreeMap<>();
        Map.Entry<Integer, String> entry = map.floorEntry(1);
    }

}

