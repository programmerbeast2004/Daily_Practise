// Last updated: 12/13/2026, 9:11:24 AM
class Solution {
    public String capitalizeTitle(String title) {
        String[] word=title.split(" ");
        for(int i=0;i<word.length;i++){
            String w=word[i].toLowerCase();
            if(w.length()<=2){
                word[i]=w;
            }
            else{
                word[i]=Character.toUpperCase(w.charAt(0))+w.substring(1);
            }
            
        }
        return String.join(" ",word);
    }
}