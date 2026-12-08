// Last updated: 12/8/2026, 12:14:57 PM
1class Solution {
2    public int findMaxConsecutiveOnes(int[] num) {
3        int max =0;
4        int count =0;
5    
6        for(int i=0; i<num.length; i++){
7
8            if(num[i] == 1){
9            count++;
10        }
11        else  {
12            count = 0;
13
14        }
15         if(count > max);
16           max = Math.max(count,max);
17        }
18        return max;
19    }
20}
21
22
23      