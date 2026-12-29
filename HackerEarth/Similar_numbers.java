import java.io.*;
import java.util.*;

public class TestClass {
    private static final long MOD = 1_000_000_007L;

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = br.readLine();
        while (line != null && line.trim().isEmpty()) {
            line = br.readLine();
        }
        if (line == null) {
            return;
        }

        StringTokenizer st = new StringTokenizer(line);
        int n = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());

        String s = br.readLine();
        while (s != null && s.trim().isEmpty()) {
            s = br.readLine();
        }
        if (s == null) {
            return;
        }
        s = s.trim();
        n = Math.min(n, s.length());

        long[] dp = new long[k + 1];
        dp[0] = 1L;

        for (int i = 0; i < n; i++) {
            int orig = s.charAt(i) - '0';
            int adj = (orig > 0 ? 1 : 0) + (orig < 9 ? 1 : 0);

            long[] ndp = new long[k + 1];
            for (int j = 0; j <= k; j++) {
                long cur = dp[j];
                if (cur == 0L) continue;

                // Keep the original digit (0 mismatches added)
                ndp[j] = (ndp[j] + cur) % MOD;

                // Change to an adjacent digit (1 mismatch added)
                if (j + 1 <= k && adj > 0) {
                    ndp[j + 1] = (ndp[j + 1] + cur * adj) % MOD;
                }
            }
            dp = ndp;
        }

        long total = 0L;
        for (int j = 0; j <= k; j++) {
            total = (total + dp[j]) % MOD;
        }

        // Exclude the original number itself
        long ans = (total - 1L + MOD) % MOD;
        System.out.println(ans);
    }
}
