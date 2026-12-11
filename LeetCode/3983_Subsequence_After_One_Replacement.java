class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int i = 0, j = 0, n = s.length();

        for (int k = 0; k < t.length(); k++) {
            char ch = t.charAt(k);

            if (ch == s.charAt(i)) {
                i++;

                if (i == n)
                    return true;

                if (j < i) {
                    j = i;
                    continue;
                }
            } else if (i == j) {
                j++;

                if (j == n)
                    return true;

                continue;
            }

            if (ch == s.charAt(j)) {
                j++;

                if (j == n)
                    return true;
            }
        }

        return false;
    }
}
