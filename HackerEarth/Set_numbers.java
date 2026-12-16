import java.io.*;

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

    private static long nextLong() throws IOException {
        int c = readByte();
        while (c <= ' ') {
            if (c == -1) return Long.MIN_VALUE;
            c = readByte();
        }
        int sign = 1;
        if (c == '-') {
            sign = -1;
            c = readByte();
        }
        long val = 0L;
        while (c > ' ') {
            val = val * 10L + (c - '0');
            c = readByte();
        }
        return val * sign;
    }

    public static void main(String[] args) throws Exception {
        in = System.in;
        long tVal = nextLong();
        if (tVal == Long.MIN_VALUE) {
            return;
        }
        int t = (int) tVal;

        StringBuilder out = new StringBuilder();
        for (int tc = 0; tc < t; tc++) {
            long n = nextLong();
            if (n == Long.MIN_VALUE) {
                break;
            }
            if (n <= 0L) {
                out.append(0).append('\n');
                continue;
            }

            int m = 64 - Long.numberOfLeadingZeros(n);
            long allOnes = (1L << m) - 1L;
            long ans = (n == allOnes) ? n : ((1L << (m - 1)) - 1L);
            out.append(ans).append('\n');
        }

        System.out.print(out.toString());
    }
}
