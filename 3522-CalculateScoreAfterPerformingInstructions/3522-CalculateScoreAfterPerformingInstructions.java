// Last updated: 12/13/2026, 9:00:18 AM
import java.util.HashSet;
import java.util.Set;

public class Solution {
    public long calculateScore(String[] instructions, int[] values) {
        int n = instructions.length;
        long score = 0;
        int i = 0;
        Set<Integer> visited = new HashSet<>();
        
        while (i >= 0 && i < n && !visited.contains(i)) {
            visited.add(i);
            if (instructions[i].equals("add")) {
                score += values[i];
                i++;
            } else if (instructions[i].equals("jump")) {
                i += values[i];
            }
        }
        
        return score;
    }
}
