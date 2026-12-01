import java.io.*;
import java.util.*;

public class TestClass {
    private static final long NEG_INF = -4_000_000_000_000_000_000L;
    private static BufferedReader br;
    private static StringTokenizer st;

    private static String nextToken() throws IOException {
        while (st == null || !st.hasMoreTokens()) {
            String line = br.readLine();
            if (line == null) {
                return null;
            }
            line = line.trim();
            if (!line.isEmpty()) {
                st = new StringTokenizer(line);
            }
        }
        return st.nextToken();
    }

    public static void main(String[] args) throws Exception {
        br = new BufferedReader(new InputStreamReader(System.in));
        String tTok = nextToken();
        if (tTok == null) {
            return;
        }
        int t = Integer.parseInt(tTok);

        StringBuilder out = new StringBuilder();
        for (int tc = 0; tc < t; tc++) {
            String nTok = nextToken();
            String pTok = nextToken();
            if (nTok == null || pTok == null) {
                break;
            }
            int n = Integer.parseInt(nTok);
            int p = Integer.parseInt(pTok);

            int[] x = new int[n];
            int[] y = new int[n];
            for (int i = 0; i < n; i++) {
                String xTok = nextToken();
                String yTok = nextToken();
                if (xTok == null || yTok == null) {
                    break;
                }
                x[i] = Integer.parseInt(xTok);
                y[i] = Integer.parseInt(yTok);
            }

            long[] dp = new long[p + 1];
            Arrays.fill(dp, NEG_INF);
            dp[0] = 0L;

            for (int i = 0; i < n; i++) {
                int cost = y[i];
                long sell = x[i];
                if (cost <= p) {
                    for (int c = p; c >= cost; c--) {
                        if (dp[c - cost] != NEG_INF) {
                            long cand = dp[c - cost] + sell;
                            if (cand > dp[c]) {
                                dp[c] = cand;
                            }
                        }
                    }
                }
            }

            long bestMoney = p;
            int minCost = 0;
            for (int c = 0; c <= p; c++) {
                if (dp[c] != NEG_INF) {
                    long curMoney = (long) p - c + dp[c];
                    if (curMoney > bestMoney || (curMoney == bestMoney && c < minCost)) {
                        bestMoney = curMoney;
                        minCost = c;
                    }
                }
            }

            out.append(minCost).append(' ').append(bestMoney).append('\n');
        }

        System.out.print(out.toString());
    }
}
