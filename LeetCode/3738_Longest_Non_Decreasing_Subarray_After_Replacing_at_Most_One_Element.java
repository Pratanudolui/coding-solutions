class Solution {
    public int longestSubarray(int[] nums) {
        int ans = 1, before = 0, clean = 0, fixed = 0;
        long pp = Long.MIN_VALUE, p = Long.MIN_VALUE;  // the two previous elements
        for (int x : nums) {
            fixed = clean > 0 ? Math.max(
                p <= x ? fixed + 1 : 0,  // replacement stays where it was
                pp <= x ? before + 2 : 2  // previous is the replaced one
            ) : 0;
            ans = Math.max(ans, Math.max(clean + 1, fixed));  // clean + 1: x is the replaced one
            int nextClean = p <= x ? clean + 1 : 1;
            before = clean;
            clean = nextClean;
            pp = p;
            p = x;
        }

        return ans;
    }
}
