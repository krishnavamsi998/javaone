package bitManipulation;

/*
https://leetcode.com/problems/single-number-ii/
 */

class SingleNumberTwo1{
    public int singleNumber(int[] nums) {
        int[] arr = new int[32];
        for(int i : nums) {
            for(int j = 0; j<32; j++) {
                if((i & (1<<j)) != 0)arr[j]++;
            }
        }

        int answer = 0;
        for(int i =0; i<32;i++) {
            if(arr[i]%3 != 0)answer |= (1<<i);
        }
        return answer;
    }b
}

class SingleNumberTwo2 {
    public int singleNumber(int[] nums) {
        int x = 0, y = 0, X = 0, Y = 0;
        for(int i : nums) {
            X = (x^i) - (y&i); //x means appears once
            Y = (x&i) + (y - (y&i)); //y means appears twice.
            x = X;
            y = Y;
        }
        return X;
    }
}