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
        int val = 0;
        while (c > ' ') {
            val = val * 10 + (c - '0');
            c = readByte();
        }
        return val * sign;
    }

    public static void main(String[] args) throws Exception {
        in = System.in;
        int n = nextInt();
        if (n == Integer.MIN_VALUE || n <= 0) {
            System.out.println(0);
            return;
        }

        int[] edgeHead = new int[n + 1];
        Arrays.fill(edgeHead, -1);
        int[] to = new int[2 * (n - 1)];
        int[] next = new int[2 * (n - 1)];
        int edgeIdx = 0;

        for (int i = 0; i < n - 1; i++) {
            int u = nextInt();
            int v = nextInt();
            to[edgeIdx] = v;
            next[edgeIdx] = edgeHead[u];
            edgeHead[u] = edgeIdx++;

            to[edgeIdx] = u;
            next[edgeIdx] = edgeHead[v];
            edgeHead[v] = edgeIdx++;
        }

        int[] depth = new int[n + 1];
        Arrays.fill(depth, -1);
        int[] queue = new int[n];
        int qHead = 0, qTail = 0;

        depth[1] = 0;
        queue[qTail++] = 1;

        long ans = 1L; // for node 1: depth[1] + 1 = 1
        while (qHead < qTail) {
            int u = queue[qHead++];
            int du = depth[u];
            for (int e = edgeHead[u]; e != -1; e = next[e]) {
                int v = to[e];
                if (depth[v] == -1) {
                    depth[v] = du + 1;
                    ans += depth[v] + 1L;
                    queue[qTail++] = v;
                }
            }
        }

        System.out.println(ans);
    }
}
