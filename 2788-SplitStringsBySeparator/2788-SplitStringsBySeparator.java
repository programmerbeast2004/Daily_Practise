// Last updated: 12/13/2026, 9:05:05 AM
class Solution {
    public List<String> splitWordsBySeparator(List<String> words, char separator) {
        List<String>res=new ArrayList<>();
        for(String word:words){
            String[] parts=word.split("\\"+separator);
            for(String p:parts){
                if(!p.isEmpty()){
                    res.add(p);
                }
            }

        }
        return res;
    }
}