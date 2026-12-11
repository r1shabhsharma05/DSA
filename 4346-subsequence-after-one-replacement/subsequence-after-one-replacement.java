class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length(), m = t.length();
        if (n > m) return false;

        int dp0 = 0;
        int dp1 = 0;

        for (int j = 0; j < m; j++) {
            char c = t.charAt(j);

            if (dp1 < n && s.charAt(dp1) == c) {
                dp1++;
            }
            dp1 = Math.max(dp1, dp0 + 1);

            if (dp1 == n) {
                return true;
            }

            if (dp0 < n && s.charAt(dp0) == c) {
                dp0++;
            }
        }

        return false;
    }
}
