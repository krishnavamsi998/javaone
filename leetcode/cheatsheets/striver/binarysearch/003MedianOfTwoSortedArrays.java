/*
https://leetcode.com/problems/median-of-two-sorted-arrays/
*/

class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int n1 = nums1.length, n2 = nums2.length;
        int x = Integer.MIN_VALUE, y = Integer.MIN_VALUE;
        int a = (n1 + n2 - 1)/2, b = (n1 + n2)/2;
        int i = 0, j = 0, count = 0;
        while(i < n1 && j < n2) {
            if(nums1[i] <= nums2[j]) {
                if(count == a)x = nums1[i];
                if(count == b) {
                    y = nums1[i];
                    break;
                }
                i++;
            } else {
                if(count == a)x = nums2[j];
                if(count == b) {
                    y = nums2[j];
                    break;
                }
                j++;
            }
            count++;
        }

        if(y == Integer.MIN_VALUE) {
            while(i < n1) {
                if(count == a)x = nums1[i];
                if(count == b) {
                    y = nums1[i];
                    break;
                }
                i++;count++;
            }
            while(j < n2) {
                if(count == a)x = nums2[j];
                if(count == b) {
                    y = nums2[j];
                    break;
                }
                j++; count++;
            }
        }

        return ((double)(x + y))/2.0;
    }
}


class Solution2 {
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


class Solution3 {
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