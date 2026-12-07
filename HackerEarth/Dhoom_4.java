import java.io.*;
import java.util.*;

public class TestClass {
    private static final int MOD = 100000;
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
        String xTok = nextToken();
        String yTok = nextToken();
        if (xTok == null || yTok == null) {
            return;
        }

        long x = Long.parseLong(xTok);
        long y = Long.parseLong(yTok);

        String nTok = nextToken();
        if (nTok == null) {
            System.out.println(-1);
            return;
        }
        int n = Integer.parseInt(nTok);

        boolean[] seenKey = new boolean[MOD];
        int[] uniqueKeys = new int[Math.min(n, MOD)];
        int kCount = 0;

        for (int i = 0; i < n; i++) {
            String kTok = nextToken();
            if (kTok == null) {
                break;
            }
            int rem = (int) (Long.parseLong(kTok) % MOD);
            if (!seenKey[rem]) {
                seenKey[rem] = true;
                uniqueKeys[kCount++] = rem;
            }
        }

        int start = (int) (x % MOD);
        int target = (int) (y % MOD);
        if (start == target) {
            System.out.println(0);
            return;
        }

        int[] dist = new int[MOD];
        Arrays.fill(dist, -1);
        dist[start] = 0;

        int[] queue = new int[MOD];
        int head = 0;
        int tail = 0;
        queue[tail++] = start;

        while (head < tail) {
            int cur = queue[head++];
            if (cur == 0 && target != 0) {
                continue;
            }
            int nextDist = dist[cur] + 1;
            long base = cur;
            for (int i = 0; i < kCount; i++) {
                int nxt = (int) ((base * uniqueKeys[i]) % MOD);
                if (nxt == 0 && target != 0) {
                    continue;
                }
                if (dist[nxt] == -1) {
                    dist[nxt] = nextDist;
                    if (nxt == target) {
                        System.out.println(nextDist);
                        return;
                    }
                    queue[tail++] = nxt;
                }
            }
        }

        System.out.println(-1);
    }
}
