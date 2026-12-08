// Last updated: 12/8/2026, 2:22:21 PM
1class Solution {
2    public List<Integer> findDisappearedNumbers(int[] nums) {
3        List<Integer> ans = new ArrayList<>();
4
5        for (int i = 0; i < nums.length; i++) {
6            int index = Math.abs(nums[i]) - 1;
7            if (nums[index] > 0)
8                nums[index] = -nums[index];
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