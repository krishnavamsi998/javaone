package Ztesting;

import java.io.*;
import java.util.*;

public class PureTesting {
    static Map<Integer, Long> map = new HashMap<>();
    public static void main(String[] args) throws InterruptedException, IOException {
//        for(int i = 0; i<= 1000000000; i++) {
//            Long answer = getMaxValue(i);
//            if(answer > Integer.MAX_VALUE) System.out.println(true);
//        }

        System.out.println(getMaxValue(1000000000));
    }

    private static Long getMaxValue(int n) {
        if(n<5)return (long)n;
        if(map.containsKey(n))return map.get((long)n);
        Long maxValue = getMaxValue(n/2) + getMaxValue(n/3) + getMaxValue(n/4);
        map.put((long)n, Math.max(maxValue, n));
        return map.get((long)n);
    }


}

