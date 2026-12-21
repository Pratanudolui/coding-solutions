import java.io.*;

public class TestClass {
    private static final int MAX_R = 1000000;
    private static final int[] SPF = new int[MAX_R + 1];

    private static final byte[] BUF = new byte[1 << 16];
    private static int head = 0, tail = 0;
    private static InputStream in;

    private static void buildSpf() {
        for (int i = 2; i <= MAX_R; i++) {
            if (SPF[i] == 0) {
                SPF[i] = i;
                if ((long) i * i <= MAX_R) {
                    for (int j = i * i; j <= MAX_R; j += i) {
                        if (SPF[j] == 0) {
                            SPF[j] = i;
                        }
                    }
                }
            }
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
        buildSpf();
        in = System.in;

        int n = nextInt();
        if (n == Integer.MIN_VALUE) {
            return;
        }

        StringBuilder out = new StringBuilder(n * 8);
        for (int i = 0; i < n; i++) {
            int r = nextInt();
            if (r == Integer.MIN_VALUE) {
                break;
            }
            int minPrime = (r >= 2 && r <= MAX_R) ? SPF[r] : r;
            out.append(r - minPrime).append('\n');
        }

        System.out.print(out.toString());
    }
}
