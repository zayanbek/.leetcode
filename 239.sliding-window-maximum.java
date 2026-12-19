/*
 * @lc app=leetcode id=239 lang=java
 *
 * [239] Sliding Window Maximum
 */

// @lc code=start

public class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {        
        int n = nums.length;

        // build segment tree

        int bitLength = 32 - Integer.numberOfLeadingZeros(n);
        int segTreeLength = 2 * (1 << bitLength);
        int[] segTree = new int[segTreeLength];

        for(int i = 0; i < n; i++) {
            segTree[i + segTreeLength / 2] = nums[i];
        }
        
        for (int i = segTreeLength / 2 - 1; i > 0; --i) {
            segTree[i] = Math.max(segTree[2 * i], segTree[2 * i + 1]);
        }

        // make multiple queries from segment tree
        int[] res = new int[n - k + 1];

        for (int leftIndex = 0; leftIndex <= n - k; leftIndex++) {
            int rightIndex = leftIndex + k - 1;

            res[leftIndex] = query(segTree, segTreeLength, leftIndex, rightIndex);
        }
    
        return res;
    }

    private int query(int[] segTree, int segTreeLength, int left, int right) {
        left += segTreeLength / 2;
        right += segTreeLength / 2;

        int max = Integer.MIN_VALUE;

        while (left <= right) {
            if (left % 2 == 1) {
                max = Math.max(max, segTree[left]);
                left++;
            }

            if (right % 2 == 0) {
                max = Math.max(max, segTree[right]);
                right--;
            }

            left /= 2;
            right /= 2;
        }

        return max;
    }
}


// @lc code=end

