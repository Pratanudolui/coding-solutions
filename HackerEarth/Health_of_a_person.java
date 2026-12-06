import java.io.*;
import java.util.*;

public class TestClass {
    private static final byte[] BUF = new byte[1 << 16];
    private static int head = 0, tail = 0;
    private static InputStream in;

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
        int res = 0;
        while (c > ' ') {
            res = res * 10 + (c - '0');
            c = readByte();
        }
        return res * sign;
    }

    public static void main(String[] args) throws Exception {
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

            int[] a = new int[n + 1];
            for (int j = 1; j <= n; j++) {
                a[j] = nextInt();
            }

            int[] b = new int[m + 1];
            for (int i = 1; i <= m; i++) {
                b[i] = nextInt();
            }

            int[] ans = new int[n + 1];
            Arrays.fill(ans, -1);

            int limit = Math.min(n, m);
            for (int i = 1; i <= limit; i++) {
                int red = b[i];
                for (int j = i; j <= n; j += i) {
                    if (ans[j] == -1 && red >= a[j]) {
                        ans[j] = i;
                    }
                }
            }

            for (int j = 1; j <= n; j++) {
                out.append(ans[j]).append('\n');
            }
        }

        System.out.print(out.toString());
    }
}
