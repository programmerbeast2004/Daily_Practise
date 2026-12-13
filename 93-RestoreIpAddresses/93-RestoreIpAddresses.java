// Last updated: 12/13/2026, 9:33:36 AM
class Solution {
    public List<String> restoreIpAddresses(String s) {
        List<String> res=new ArrayList<>();
        backtrack(s,0,0,"",res);
        return res;
    }
    private static void backtrack(String s,int idx,int p,String curr,List<String>res){
        if(p==4 && idx==s.length()){
            res.add(curr.substring(0,curr.length()-1));
            return;
        }
        if(p==4 || idx==s.length()) return;
        for(int len=1;len<=3&& idx+len<=s.length();len++){
            String seg=s.substring(idx,idx+len);
            if(seg.startsWith("0")&&seg.length()>1) continue;
            if(Integer.parseInt(seg)>255)continue;
            backtrack(s,idx+len,p+1,curr+seg+'.',res);
        }
    }
}