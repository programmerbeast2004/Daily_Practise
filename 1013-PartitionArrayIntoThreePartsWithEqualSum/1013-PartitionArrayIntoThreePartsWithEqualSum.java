// Last updated: 12/23/2026, 2:07:01 PM
1class Solution {
2    public boolean canThreePartsEqualSum(int[] arr) {
3        int totalSum=0;
4        for(int num:arr){
5            totalSum+=num;
6        }
7
8        if(totalSum%3!=0) return false;
9
10        int t=totalSum/3;
11        int cs=0;
12        int ps=0;
13
14        for(int num:arr){
15            cs+=num;
16            if(cs==t){
17                ps++;
18                cs=0;
19            }
20        }
21
22        return ps>=3;
23    }
24}