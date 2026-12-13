// Last updated: 12/13/2026, 9:30:05 AM
class Solution {
    public List<Integer> diffWaysToCompute(String e) {
        List<Integer> res=new ArrayList<>();
        for(int i=0;i<e.length();i++){
            char o=e.charAt(i);
            if(o=='+' || o=='-' || o=='*'){
                List<Integer> s1=diffWaysToCompute(e.substring(0,i));
                List<Integer> s2=diffWaysToCompute(e.substring(i+1));
                for(int a:s1){
                    for(int b:s2){
                        if(o=='+') res.add(a+b);
                        else if(o=='-')res.add(a-b);
                        else if(o=='*') res.add(a*b);
                    }
                }
            }
        }
        if(res.isEmpty()) res.add(Integer.parseInt(e));
        return res;
    }
}