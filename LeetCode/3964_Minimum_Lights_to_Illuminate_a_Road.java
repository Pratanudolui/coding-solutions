class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int r = -1;

        for (int i = 0; i < n; i++) {
            int x = lights[i];

            if (x > 0)
                r = Math.max(r, i + x);
            else if (i <= r)
                lights[i] = -1;
        }

        int l = n, gap = 0, ans = 0;

        for (int i = n - 1; i >= 0; i--) {
            int x = lights[i];

            if (x > 0)
                l = Math.min(l, i - x);

            if (x == 0 && i < l) {
                gap++;
            } else {
                ans += (gap + 2) / 3;
                gap = 0;
            }
        }

        return ans + (gap + 2) / 3;
    }
}
