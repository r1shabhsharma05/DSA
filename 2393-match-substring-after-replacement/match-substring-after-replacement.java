class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] isMapped = new boolean[128][128];
        for (char[] map : mappings) {
            isMapped[map[0]][map[1]] = true;
        }

        int sLen = s.length();
        int subLen = sub.length();

        for (int i = 0; i <= sLen - subLen; i++) {
            if (canMatch(s, i, sub, isMapped)) {
                return true;
            }
        }

        return false;
    }

    private boolean canMatch(String s, int start, String sub, boolean[][] isMapped) {
        for (int j = 0; j < sub.length(); j++) {
            char subChar = sub.charAt(j);
            char sChar = s.charAt(start + j);

            if (subChar != sChar && !isMapped[subChar][sChar]) {
                return false;
            }
        }
        return true;
    }
}
