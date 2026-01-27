package bitManipulation;


/*
https://leetcode.com/problems/single-number-iii/description/
 */
class SingleNumberThree {
    public int[] singleNumber(int[] nums) {
        int xor = 0;
        for(int i : nums) xor^=i;
        int setBit = (xor & ~(xor - 1));
        int a = 0, b = 0;
        for(int i : nums) {
            if((setBit & i) != 0)a ^= i;
            else b ^= i;
        }
        return new int[]{a,b};
    }
}