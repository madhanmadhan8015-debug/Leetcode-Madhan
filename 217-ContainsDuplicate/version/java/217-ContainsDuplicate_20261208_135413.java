// Last updated: 12/8/2026, 1:54:13 PM
1class Solution {
2    public boolean containsDuplicate(int[] nums) {
3        int n = nums.length;
4        Arrays.sort(nums);
5        for (int i = 1; i < n; i++) {
6            if (nums[i] == nums[i - 1])
7                return true;
8        }
9        return false;
10    }
11}