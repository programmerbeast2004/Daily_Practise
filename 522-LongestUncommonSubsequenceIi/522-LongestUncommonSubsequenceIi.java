// Last updated: 12/13/2026, 9:27:18 AM

class Solution {
    public int findLUSlength(String[] strs) {
        int n = strs.length;
        int ans = -1;

        for (int i = 0; i < n; i++) {
            boolean un = true;

            for (int j = 0; j < n; j++) {
                if (i == j) {
                    continue;
                }

                if (isSub(strs[i], strs[j])) {
                    un = false;
                    break;
                }
            }

            if (un) {
                ans = Math.max(ans, strs[i].length());
            }
        }

        return ans;
    }

    private boolean isSub(String a, String b) {
        int i = 0;
        int j = 0;

        while (i < a.length() && j < b.length()) {
            if (a.charAt(i) == b.charAt(j)) {
                i++;
            }
            j++;
        }

        return i == a.length();
    }
}
