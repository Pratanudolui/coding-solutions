import java.io.*;
import java.util.*;

public class TestClass {
    private static final long INF = Long.MAX_VALUE / 4;
    private static final long MOD1 = 1_000_000_007L;
    private static final long MOD2 = 1_000_000_009L;

    // Fast byte-buffered input
    private static final byte[] BUF = new byte[1 << 16];
    private static int bufHead = 0, bufTail = 0;
    private static InputStream in;

    private static int readByte() throws IOException {
        if (bufHead >= bufTail) {
            bufHead = 0;
            bufTail = in.read(BUF, 0, BUF.length);
            if (bufTail <= 0) return -1;
        }
        return BUF[bufHead++];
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

    // Flat adjacency list arrays
    private static int[] head, next, to;
    private static long[] weight;
    private static int edgeIdx = 0;

    private static void addEdge(int u, int v, long w) {
        to[edgeIdx] = v;
        weight[edgeIdx] = w;
        next[edgeIdx] = head[u];
        head[u] = edgeIdx++;
    }

    // Primitive binary min-heap
    private static int[] heapV;
    private static long[] heapD;
    private static int heapSize;

    private static void heapPush(int v, long d) {
        int i = heapSize++;
        while (i > 0) {
            int p = (i - 1) >>> 1;
            if (heapD[p] <= d) break;
            heapV[i] = heapV[p];
            heapD[i] = heapD[p];
            i = p;
        }
        heapV[i] = v;
        heapD[i] = d;
    }

    private static int heapPopV() {
        int res = heapV[0];
        int lastIdx = --heapSize;
        if (lastIdx > 0) {
            int lv = heapV[lastIdx];
            long ld = heapD[lastIdx];
            int i = 0;
            int half = lastIdx >>> 1;
            while (i < half) {
                int child = (i << 1) + 1;
                long cd = heapD[child];
                int right = child + 1;
                if (right < lastIdx && heapD[right] < cd) {
                    child = right;
                    cd = heapD[right];
                }
                if (ld <= cd) break;
                heapV[i] = heapV[child];
                heapD[i] = cd;
                i = child;
            }
            heapV[i] = lv;
            heapD[i] = ld;
        }
        return res;
    }

    private static int dijkstra(int n, int src, long[] dist, int[] order) {
        Arrays.fill(dist, INF);
        dist[src] = 0L;
        heapSize = 0;
        heapPush(src, 0L);

        int orderLen = 0;
        while (heapSize > 0) {
            long d = heapD[0];
            int u = heapPopV();
            if (d != dist[u]) continue;
            order[orderLen++] = u;

            for (int e = head[u]; e != -1; e = next[e]) {
                int v = to[e];
                long nd = d + weight[e];
                if (nd < dist[v]) {
                    dist[v] = nd;
                    heapPush(v, nd);
                }
            }
        }
        return orderLen;
    }

    private static void countWays(int src, long[] dist, int[] order, int orderLen, long[] w1, long[] w2) {
        w1[src] = 1L;
        w2[src] = 1L;
        for (int i = 0; i < orderLen; i++) {
            int u = order[i];
            long wu1 = w1[u];
            long wu2 = w2[u];
            if (wu1 == 0L && wu2 == 0L) continue;
            long du = dist[u];
            for (int e = head[u]; e != -1; e = next[e]) {
                int v = to[e];
                if (du + weight[e] == dist[v]) {
                    long s1 = w1[v] + wu1;
                    if (s1 >= MOD1) s1 -= MOD1;
                    w1[v] = s1;

                    long s2 = w2[v] + wu2;
                    if (s2 >= MOD2) s2 -= MOD2;
                    w2[v] = s2;
                }
            }
        }
    }

    public static void main(String[] args) throws Exception {
        in = System.in;
        long nVal = nextLong();
        if (nVal == Long.MIN_VALUE) return;
        int n = (int) nVal;
        int m = (int) nextLong();

        head = new int[n + 1];
        Arrays.fill(head, -1);
        next = new int[2 * m];
        to = new int[2 * m];
        weight = new long[2 * m];

        for (int i = 0; i < m; i++) {
            int u = (int) nextLong();
            int v = (int) nextLong();
            long w = nextLong();
            addEdge(u, v, w);
            addEdge(v, u, w);
        }

        // Heap capacity: worst-case m + 5 pushes per Dijkstra run
        int cap = Math.max(n + 5, 2 * m + 5);
        heapV = new int[cap];
        heapD = new long[cap];

        long[] dist1 = new long[n + 1];
        int[] order1 = new int[n];
        int len1 = dijkstra(n, 1, dist1, order1);

        long[] distN = new long[n + 1];
        int[] orderN = new int[n];
        int lenN = dijkstra(n, n, distN, orderN);

        long sp = dist1[n];

        long[] w1 = new long[n + 1];
        long[] w2 = new long[n + 1];
        countWays(1, dist1, order1, len1, w1, w2);

        long[] r1 = new long[n + 1];
        long[] r2 = new long[n + 1];
        countWays(n, distN, orderN, lenN, r1, r2);

        long total1 = w1[n];
        long total2 = w2[n];

        StringBuilder out = new StringBuilder(n * 5);
        for (int v = 1; v <= n; v++) {
            if (dist1[v] + distN[v] != sp) {
                out.append("none\n");
            } else {
                long c1 = (w1[v] * r1[v]) % MOD1;
                long c2 = (w2[v] * r2[v]) % MOD2;
                if (c1 == total1 && c2 == total2) {
                    out.append("all\n");
                } else {
                    out.append("some\n");
                }
            }
        }
        System.out.print(out.toString());
    }
}
