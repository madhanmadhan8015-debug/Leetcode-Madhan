// Last updated: 12/8/2026, 2:23:06 PM
1class Solution {
2    public List<Integer> findDisappearedNumbers(int[] nums) {
3        List<Integer> ans = new ArrayList<>();
4
5        for (int i = 0; i < nums.length; i++) {
6            int ind= Math.abs(nums[i]) - 1;
7            if (nums[ind] > 0)
8                nums[ind] = -nums[ind];
9        }
10
11        for (int i = 0; i < nums.length; i++) {
12            if (nums[i] > 0)
13                ans.add(i + 1);
14        }
15
16        return ans;
17    }
18}