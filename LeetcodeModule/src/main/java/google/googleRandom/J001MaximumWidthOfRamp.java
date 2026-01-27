package google.googleRandom;

import java.util.*;

class MaximumWidthOfRamp {
    public int maxWidthRamp(int[] nums) {
        int n = nums.length;
        List<Integer> stk = new ArrayList<>();
        int ramp = 0;
        for(int i = 0; i<n; i++ ) {
            if(stk.isEmpty() || nums[stk.getLast()] > nums[i]) stk.add(i);
            int ind = bs(nums, stk, 0, stk.size() - 1, nums[i]);
            ramp = Math.max(ramp, i - ind );
        }
        return ramp;
    }

    private int bs(int[] nums, List<Integer> arr, int l, int r, int find) {
        while(l <= r) {
            int mid = (l + r)/2;
            if(nums[arr.get(mid)] <= find) r = mid - 1;
            else l = mid + 1;
        }

        return arr.get(l);
    }
}

class MaximumWidthOfRamp2 {
    public int maxWidthRamp(int[] nums) {
        List<Integer> stack = new ArrayList<>();
        int n = nums.length, ramp = 0;
        for(int i = n-1; i>=0; i--) {
            if(stack.isEmpty() || nums[stack.getLast()] < nums[i])stack.add(i);
            int ind = bs(nums, stack, nums[i]);
            ramp = Math.max(ramp, ind - i);
        }
        return ramp;
    }

    private int bs(int[] nums, List<Integer> stack, int find) {
        int l = 0, r = stack.size() - 1;
        while(l <= r) {
            int mid = (l + r)/2;
            if(nums[stack.get(mid)] >= find) r = mid - 1;
            else l = mid + 1;
        }
        return stack.get(l);
    }
}
