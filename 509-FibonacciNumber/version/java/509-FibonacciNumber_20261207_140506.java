// Last updated: 12/7/2026, 2:05:06 PM
1class Solution {
2    public int fib(int n) {
3      if (n<=1) return n;
4
5      int a = 0;
6      int b = 1;
7
8      for(int i=2;i<=n;i++){
9        int c=a+b;
10
11        a=b;
12        b=c;
13      }
14      return b;
15        
16    }
17}