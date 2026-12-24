/*
 * @lc app=leetcode id=77 lang=java
 *
 * [77] Combinations
 */

// @lc code=start
class Solution {
    private List<List<Integer>> result = new ArrayList<>();
    private List<Integer> path = new ArrayList<>();
    private int n, k;

    public List<List<Integer>> combine(int n, int k) { 
        this.n = n; this.k = k;
        dfs(1);
        return result;
    }

    private void dfs(int root) {
        int len = path.size();
        if (len == k) {
            result.add(new ArrayList<>(path));
            return;
        }

        for (int i = root; i < n - k + len + 2; i++) {
            path.add(i);
            dfs(i + 1);
            path.removeLast();
        }
    }
}
// @lc code=end

