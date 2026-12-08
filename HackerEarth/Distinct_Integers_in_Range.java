import java.io.*;
import java.util.*;

public class TestClass {
    private static final int MAX_VAL = 5000;
    private static final int WORDS = (MAX_VAL + 64) / 64; // 79 longs cover 0..5055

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

    private static long[][] buildTree(int[] arr, int n, int size) {
        long[][] tree = new long[2 * size][WORDS];
        for (int i = 0; i < n; i++) {
            int val = arr[i];
            tree[size + i][val >>> 6] |= (1L << (val & 63));
        }
        for (int idx = size - 1; idx >= 1; idx--) {
            long[] cur = tree[idx];
            long[] left = tree[2 * idx];
            long[] right = tree[2 * idx + 1];
            for (int w = 0; w < WORDS; w++) {
                cur[w] = left[w] | right[w];
            }
        }
        return tree;
    }

    private static void accumulateRange(long[][] tree, int size, int l, int r, long[] acc) {
        int leftIdx = l - 1 + size;
        int rightIdx = r - 1 + size;
        while (leftIdx <= rightIdx) {
            if ((leftIdx & 1) == 1) {
                long[] node = tree[leftIdx];
                for (int w = 0; w < WORDS; w++) {
                    acc[w] |= node[w];
                }
                leftIdx++;
            }
            if ((rightIdx & 1) == 0) {
                long[] node = tree[rightIdx];
                for (int w = 0; w < WORDS; w++) {
                    acc[w] |= node[w];
                }
                rightIdx--;
            }
            leftIdx >>>= 1;
            rightIdx >>>= 1;
        }
    }

    public static void main(String[] args) throws Exception {
        in = System.in;
        int nVal = nextInt();
        if (nVal == Integer.MIN_VALUE) {
            return;
        }
        int n = nVal;

        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = nextInt();
        }

        int[] b = new int[n];
        for (int i = 0; i < n; i++) {
            b[i] = nextInt();
        }

        int qVal = nextInt();
        if (qVal == Integer.MIN_VALUE) {
            return;
        }
        int q = qVal;

        int size = 1;
        while (size < n) {
            size <<= 1;
        }

        long[][] treeA = buildTree(a, n, size);
        long[][] treeB = buildTree(b, n, size);

        long[] acc = new long[WORDS];
        StringBuilder out = new StringBuilder();

        for (int i = 0; i < q; i++) {
            int l1 = nextInt();
            int r1 = nextInt();
            int l2 = nextInt();
            int r2 = nextInt();
            if (l1 == Integer.MIN_VALUE || r1 == Integer.MIN_VALUE ||
                l2 == Integer.MIN_VALUE || r2 == Integer.MIN_VALUE) {
                break;
            }

            Arrays.fill(acc, 0L);
            accumulateRange(treeA, size, l1, r1, acc);
            accumulateRange(treeB, size, l2, r2, acc);

            int distinctCount = 0;
            for (int w = 0; w < WORDS; w++) {
                distinctCount += Long.bitCount(acc[w]);
            }
            out.append(distinctCount).append('\n');
        }

        System.out.print(out.toString());
    }
}
