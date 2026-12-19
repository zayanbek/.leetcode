/*
 * @lc app=leetcode id=27 lang=java
 *
 * [27] Remove Element
 */

// @lc code=start
class Solution {
    public int removeElement(int[] nums, int val) {
        ArrayList<Integer> res = new ArrayList<Integer>();

        for (int n : nums) if (n != val) res.add(n);

        int k = res.size();

        for(int i = 0; i < k; i++) nums[i] = res.get(i);

        return k;
    }
}
// @lc code=end

