package google;
import java.util.*;

//This is a stable sort and the best know stable sort algorithm takes O(n^2) without extra space
//So there is no solution with O(1) space complexity while keeping the time complexity to O(n)
class Solution {
    public int[] rearrangeArray(int[] nums) {
        int n = nums.length;
        int[] result = new int[n];

        int posIndex = 0;
        int negIndex = 1;

        for (int num : nums) {
            if (num > 0) {
                result[posIndex] = num;
                posIndex += 2;
            } else {
                result[negIndex] = num;
                negIndex += 2;
            }
        }

        return result;
    }
}

//If stable sort is not required, we can sort them in place

class Solution2 {
    public void rearrange(int[] nums) {
        int i = 0, j = 0;
        while (j < nums.length) {
            if ((i % 2 == 0 && nums[j] > 0) || (i % 2 == 1 && nums[j] < 0)) {
                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;
                i++;
            }
            j++;
        }
    }

}

