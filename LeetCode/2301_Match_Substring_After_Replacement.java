class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int m = sub.length();
        int words = (m + 63) / 64;
        long[][] base = new long[128][words];
        long[][] mask = new long[128][words];

        for (int j = 0; j < m; j++) {
            base[sub.charAt(j)][j / 64] |= 1L << (j % 64);
        }
        for (int c = 0; c < 128; c++) {
            mask[c] = base[c].clone();
        }
        for (char[] pair : mappings) {
            for (int w = 0; w < words; w++) {
                mask[pair[1]][w] |= base[pair[0]][w];
            }
        }

        long[] state = new long[words];
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            long carry = 1;
            for (int w = 0; w < words; w++) {
                long nextCarry = state[w] >>> 63;
                state[w] = ((state[w] << 1) | carry) & mask[c][w];
                carry = nextCarry;
            }
            if (((state[(m - 1) / 64] >>> ((m - 1) % 64)) & 1L) != 0) {
                return true;
            }
        }
        return false;
    }
}
