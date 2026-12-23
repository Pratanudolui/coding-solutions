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
            int n = (int) nextLong();
            long evenCount = 0L;
            long oddCount = 0L;

            for (int i = 0; i < n; i++) {
                long x = nextLong();
                if ((x & 1L) == 0L) {
                    evenCount++;
                } else {
                    oddCount++;
                }
            }

            out.append(evenCount * oddCount).append('\n');
        }

        System.out.print(out.toString());
    }
}
