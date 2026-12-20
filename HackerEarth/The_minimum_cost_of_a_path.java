import java.io.*;

public class TestClass {
    private static final int MAX_K = 100000;
    private static final int[] SPF = new int[MAX_K + 1];
    private static final int[] OMEGA = new int[MAX_K + 1];

    private static final byte[] BUF = new byte[1 << 16];
    private static int head = 0, tail = 0;
    private static InputStream in;

    private static void buildSieve() {
        for (int i = 2; i <= MAX_K; i++) {
            SPF[i] = i;
        }
        for (int i = 2; (long) i * i <= MAX_K; i++) {
            if (SPF[i] == i) {
                for (int j = i * i; j <= MAX_K; j += i) {
                    if (SPF[j] == j) {
                        SPF[j] = i;
                    }
                }
            }
        }
        OMEGA[1] = 0;
        for (int x = 2; x <= MAX_K; x++) {
            OMEGA[x] = 1 + OMEGA[x / SPF[x]];
        }
    }

    private static int readByte() throws IOException {
        if (head >= tail) {
            head = 0;
            tail = in.read(BUF, 0, BUF.length);
            if (tail <= 0) return -1;
        }
        return BUF[head++];
    }

    private static int nextInt() throws IOException {
        int c = readByte();
        while (c <= ' ') {
            if (c == -1) return Integer.MIN_VALUE;
            c = readByte();
        }
        int sign = 1;
        if (c == '-') {
            sign = -1;
            c = readByte();
        }
        int val = 0;
        while (c > ' ') {
            val = val * 10 + (c - '0');
            c = readByte();
        }
        return val * sign;
    }

    public static void main(String[] args) throws Exception {
        buildSieve();
        in = System.in;

        int t = nextInt();
        if (t == Integer.MIN_VALUE) {
            return;
        }

        StringBuilder out = new StringBuilder();
        for (int tc = 0; tc < t; tc++) {
            int n = nextInt();
            int m = nextInt();
            if (n == Integer.MIN_VALUE || m == Integer.MIN_VALUE) {
                break;
            }

            long[] dp = new long[m];
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < m; j++) {
                    int k = nextInt();
                    int cellCost = (k >= 1 && k <= MAX_K) ? OMEGA[k] : 0;

                    if (i == 0 && j == 0) {
                        dp[0] = cellCost;
                    } else if (i == 0) {
                        dp[j] = dp[j - 1] + cellCost;
                    } else if (j == 0) {
                        dp[0] = dp[0] + cellCost;
                    } else {
                        dp[j] = Math.min(dp[j], dp[j - 1]) + cellCost;
                    }
                }
            }
            out.append(dp[m - 1]).append('\n');
        }

        System.out.print(out.toString());
    }
}
