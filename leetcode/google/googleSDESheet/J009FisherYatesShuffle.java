package google.googleSDESheet;

import java.util.Random;

/*
https://leetcode.com/problems/shuffle-an-array/
 */
class FisherYatesShuffle {
    private int[] original, copy;
    private Random random = new Random();
    public FisherYatesShuffle(int[] nums) {
        this.original = nums.clone();
        this.copy = nums.clone();
    }

    public int[] reset() {
        return this.original.clone();
    }

    public int[] shuffle() {
        for(int i = copy.length - 1; i>0; i--) {
            int j = random.nextInt(i + 1);
            swap(i, j);
        }
        return copy;
    }

    private void swap(int i, int j) {
        int temp = copy[i];
        copy[i] = copy[j];
        copy[j] = temp;
    }
}