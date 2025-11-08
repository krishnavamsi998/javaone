package cheatsheets.striver.binarysearch;

public class J003SingleElementInSortedArray {
    public static class Solution1 {
        public int singleNonDuplicate(int[] nums) {
            if(nums.length == 1)return nums[0];
            int n = nums.length;
            if(nums[0] != nums[1])return nums[0];
            else if(nums[n-1] != nums[n-2])return nums[n-1];

            int l = 0, r = n - 1;

            while (l <= r) {
                int mid = (l + r)/2;
                if(nums[mid] != nums[mid-1]  && nums[mid] != nums[mid + 1])return nums[mid];
                else if(mid%2 == 0) {
                    if(nums[mid] == nums[mid+1]) l = mid + 1;
                    else r = mid - 1;
                } else {
                    if(nums[mid] == nums[mid + 1]) r = mid - 1;
                    else l = mid + 1;
                }
            }
            return nums[l];
        }
    }

}
