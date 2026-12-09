// Last updated: 12/9/2026, 1:50:40 PM
1class Solution {
2    public int[] runningSum(int[] nums) {
3        int n=nums.length;
4        for(int i=1;i<n;i++)
5          nums[i]=nums[i]+nums[i-1];
6        return nums;
7        
8    }
9}