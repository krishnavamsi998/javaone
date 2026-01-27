package dpGFG;

import java.util.ArrayList;

/*
https://www.geeksforgeeks.org/problems/pascal-triangle0652/1

nCr = nC(r-1)*[(n-r+1)/r]
 */
class NthRowOfPascalTriangle {
    ArrayList<Integer> nthRowOfPascalTriangle(int n) {
        n--;
        ArrayList<Integer> answer = new ArrayList<>();
        answer.add(1);
        for(int i = 1; i<=n; i++) {
            int prev = answer.get(answer.size() - 1);
            int curr = prev*(n-i+1)/i; //multiplication happens before division
            answer.add(curr);
        }
        return answer;
    }
}
