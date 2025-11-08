package cheatsheets.striver.heap;

import java.util.List;
import java.util.PriorityQueue;

/*
https://leetcode.com/problems/smallest-range-covering-elements-from-k-lists/description/
 */
public class J008SmallestRangeCoveringKLists {
    public static class Solution {
        private class Element {
            int val, row, index;
            Element(int v, int r, int i) {
                this.val = v;
                this.row = r;
                this.index = i;
            }
        }
        public int[] smallestRange(List<List<Integer>> nums) {
            PriorityQueue<Element> pq = new PriorityQueue<>((a, b) -> a.val - b.val);

            int max = Integer.MIN_VALUE;
            for(int i = 0; i<nums.size(); i++) {
                pq.add(new Element(nums.get(i).get(0), i, 0));
                max = Math.max(max, nums.get(i).get(0));
            }

            int start = 0, end = Integer.MAX_VALUE;
            while(pq.size() == nums.size()) {
                Element curr = pq.poll();
                int min = curr.val;

                if(max - min < end - start) {
                    start = min;
                    end = max;
                }

                if(curr.index + 1 < nums.get(curr.row).size()) {
                    int val = nums.get(curr.row).get(curr.index + 1);
                    max = Math.max(max, val);
                    pq.add(new Element(val, curr.row, curr.index + 1));
                }
            }

            return new int[]{start, end};
        }
    }
}
