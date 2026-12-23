class Solution {
    public long appealSum(String s) {
        int[] last = new int[26];
        Arrays.fill(last, -1);

        int n = s.length();
        long ans = 0;
        for (int i = 0; i < n; i++) {
            int c = s.charAt(i) - 'a';
            long starts = i - last[c];
            long ends = n - i;
            ans += starts * ends;
            last[c] = i;
        }

        return ans;
    }
}
