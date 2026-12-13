// Last updated: 12/13/2026, 9:28:58 AM
class Solution {
    public int firstUniqChar(String s) {
        int n=s.length();
        int[] freq=new int[26];
        Queue<Integer> q=new LinkedList<>();
        for(int i=0;i<n;i++){
            int ch=s.charAt(i)-'a';
            freq[ch]++;
            q.offer(i);
        }
        while(!q.isEmpty() && freq[s.charAt(q.peek())-'a']>1){
            q.poll();
        }
        return q.isEmpty() ? -1 :q.peek();

    }
}