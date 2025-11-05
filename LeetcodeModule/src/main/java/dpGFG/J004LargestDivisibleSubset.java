package dpGFG;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

class LargestDivisibleSubset1 {
    private int maxLen;
    private List<Integer> answer;

    public ArrayList<Integer> largestDivisibleSubset(int[] arr) {
        this.maxLen = 0;
        this.answer = new ArrayList<>();

        Arrays.sort(arr);
        List<List<Integer>> answers = new ArrayList<>(arr.length);
        for(int i = 0; i<arr.length; i++)answers.add(new ArrayList<>());
        rec(arr, 0, answers);

        return new ArrayList<>(answer);
    }

    private void rec(int[] arr, int ind, List<List<Integer>> answers) {
        if(ind == arr.length) return;

        rec(arr, ind + 1, answers);

        answers.get(ind).add(arr[ind]);

        for(int i = ind + 1; i < arr.length; i++) {
            if(arr[i]%arr[ind] == 0 && answers.get(ind).size() + 1 > answers.get(ind).size()) {
                answers.get(ind).clear();
                answers.get(ind).add(arr[ind]);
                answers.get(ind).addAll(answers.get(i));
                System.out.println("ind: " + arr[ind]);
                for(int j : answers.get(i)) {
                    System.out.print(j + ", ");
                }
                System.out.println();
            }
        }

        if(answers.get(ind).size() > this.maxLen) {
            this.maxLen = answers.get(ind).size();
            this.answer = answers.get(ind);
        }
        return;
    }
}


class LargestDivisibleSubset2_reverseLexicallyLargest {
    public ArrayList<Integer> largestDivisibleSubset(int[] arr) {

        Arrays.sort(arr);
        int n = arr.length;
        int[] count = new int[n];
        int[] prev = new int[n];
        Arrays.fill(count, 1);
        Arrays.fill(prev, -1);

        int maxIndex = n - 1, maxCount = 1;
        for(int i = 1; i<n; i++) {
            for(int j = 0; j<i; j++) {
                if(arr[i]%arr[j] == 0 && count[j] + 1 >= count[i]) {
                    // >= means reverse lexically largest ending with i
                    // > means reverse lexicallly smallest ending with i
                    count[i] = count[j] + 1;
                    prev[i] = j;
                }
            }
            if(count[i] >= maxCount) {
                // >= means reverse lexically largest among all duplicates
                // > means lexically smallest among all duplicates

                // >= before and > here means - the largest reverse lexical value among all answers ending with the smallest arr[i]
                // >= before and >= here means - the largest reverse lexical value among all answers ending with the largest arr[i]
                // > before and > here means - the smallest reverse lexical value among all answers ending with the smallest arr[i]
                // > before and >= here means - the smallest reverse lexical value among all answers ending with the largest arr[i]
                maxCount = count[i];
                maxIndex = i;
            }
        }

        ArrayList<Integer> answer = new ArrayList<>();

        while(maxIndex != -1) {
            answer.add(arr[maxIndex]);
            maxIndex = prev[maxIndex];
        }

        Collections.reverse(answer);
        return answer;

    }
}

class LargestDivisibleSubset3_lexicallyLargest {
    public ArrayList<Integer> largestDivisibleSubset(int[] arr) {

        Arrays.sort(arr);
        int n = arr.length;
        int[] count = new int[n];
        int[] next = new int[n];
        Arrays.fill(count, 1);
        Arrays.fill(next, n);

        int maxIndex = n - 1, maxCount = 1;
        for(int i = n-1; i>=0; i--) {
            for(int j = n-1; j>i; j--) {
                if(arr[j]%arr[i] == 0 && count[j] + 1 > count[i]) {
                    // >= means lexically smallest starting with i
                    // > means lexicallly largest starting with i
                    count[i] = count[j] + 1;
                    next[i] = j;
                }
            }
            if(count[i] > maxCount) {
                // >= means lexically smallest among all duplicates
                // > means lexically largest among all duplicates

                // >= before and > here means - the smallest lexical value starting with the largest arr[i]
                // >= before and >= here means - the smallest lexical value starting with the smallest arr[i]
                // > before and > here means - the largest lexical value starting with the largest arr[i]
                // > before and >= here means - the largest lexical value starting with the smallest arr[i]
                maxCount = count[i];
                maxIndex = i;
            }
        }

        ArrayList<Integer> answer = new ArrayList<>();

        while(maxIndex != n) {
            answer.add(arr[maxIndex]);
            maxIndex = next[maxIndex];
        }


        return answer;

    }
}