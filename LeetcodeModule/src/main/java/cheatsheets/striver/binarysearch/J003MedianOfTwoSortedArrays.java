/*
https://leetcode.com/problems/median-of-two-sorted-arrays/
*/


public class J003MedianOfTwoSortedArrays {
    public static class Solution1 {
        public double findMedianSortedArrays(int[] nums1, int[] nums2) {
            int n1 = nums1.length, n2 = nums2.length;
            if(n1 > n2) return findMedianSortedArrays(nums2, nums1);
            int mid = (n1 + n2)/2;
            int l = 0, r = n1;
            while(l <= r) {
                int mid1 = (l + r)/2;
                int mid2 = mid - mid1;

                int l1 = Integer.MIN_VALUE, l2 = Integer.MIN_VALUE;
                int r1 = Integer.MAX_VALUE, r2 = Integer.MAX_VALUE;
                if(mid1 < n1)r1 = nums1[mid1];
                if(mid2 < n2)r2 = nums2[mid2];
                if(mid1 - 1 >=0)l1 = nums1[mid1 - 1];
                if(mid2 - 1 >=0)l2 = nums2[mid2 - 1];

                if(l1 <= r2 && l2 <= r1) {
                    if((n1 + n2)%2 == 1)return Integer.min(r1, r2);
                    else return ( (double)Integer.max(l1, l2) + (double)Integer.min(r1, r2))/2.0;
                }

                if(l1 > r2)r = mid1 - 1;
                else l = mid1 + 1;
            }
            return -1;
        }
    }

    public static class Solution2 {
        public double findMedianSortedArrays(int[] nums1, int[] nums2) {
            int n1 = nums1.length, n2 = nums2.length;
            if(n1 > n2) return findMedianSortedArrays(nums2, nums1);
            int mid = (n1 + n2)/2;
            int l = -1, r = n1 - 1;
            while(l <= r) {
                int mid1 = (l + r)/2;
                int mid2 = mid - mid1 - 2;

                int l1 = Integer.MIN_VALUE, l2 = Integer.MIN_VALUE;
                int r1 = Integer.MAX_VALUE, r2 = Integer.MAX_VALUE;

                if(mid1 >= 0) l1 = nums1[mid1];
                if(mid2 >= 0) l2 = nums2[mid2];
                if(mid1 + 1 < n1) r1 = nums1[mid1 + 1];
                if(mid2 + 1 < n2) r2 = nums2[mid2 + 1];

                if(l1 <= r2 && l2 <= r1) {
                    if((n1 + n2)%2 == 1) return Integer.min(r1, r2);
                    else return ( (double)Integer.max(l1, l2) + (double)Integer.min(r1, r2))/2.0;
                }

                if(l2 > r1)l = mid1 + 1;
                else r = mid1 - 1;
            }
            return -1;
        }
    }
}
