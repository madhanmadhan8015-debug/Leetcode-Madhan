// Last updated: 12/7/2026, 2:01:23 PM
1class Solution {
2    public int climbStairs(int n) {
3      int a = 1;
4      int b = 1;
5      for(int i=2;i<=n;i++){
6        int  c= a+b;
7         a=b;
8         b=c;
9
10    
11      }
12      return b;
13    }
14}