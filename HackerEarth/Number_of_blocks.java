import java.io.*;
import java.util.*;

public class TestClass {
    private static class DSU {
        int[] parent;
        int[] rank;

        DSU(int n) {
            parent = new int[n];
            rank = new int[n];
            for (int i = 0; i < n; i++) {
                parent[i] = i;
            }
        }

        int find(int x) {
            while (parent[x] != x) {
                parent[x] = parent[parent[x]];
                x = parent[x];
            }
            return x;
        }

        boolean union(int a, int b) {
            int ra = find(a);
            int rb = find(b);
            if (ra == rb) {
                return false;
            }
            if (rank[ra] < rank[rb]) {
                int tmp = ra;
                ra = rb;
                rb = tmp;
            }
            parent[rb] = ra;
            if (rank[ra] == rank[rb]) {
                rank[ra]++;
            }
            return true;
        }
    }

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
        if (n == Integer.MIN_VALUE || n <= 1) {
            System.out.println(0);
            return;
        }

        int[] a = new int[n];
        int maxVal = 0;
        for (int i = 0; i < n; i++) {
            a[i] = nextInt();
            if (a[i] > maxVal) {
                maxVal = a[i];
            }
        }

        @SuppressWarnings("unchecked")
        List<Integer>[] buckets = new ArrayList[maxVal + 1];

        for (int i = 0; i < n; i++) {
            int val = a[i];
            for (int d = 1; (long) d * d <= val; d++) {
                if (val % d == 0) {
                    if (buckets[d] == null) buckets[d] = new ArrayList<>();
                    buckets[d].add(i);
                    int other = val / d;
                    if (other != d) {
                        if (buckets[other] == null) buckets[other] = new ArrayList<>();
                        buckets[other].add(i);
                    }
                }
            }
        }

        DSU dsu = new DSU(n);
        long totalBlocks = 0L;
        int edgesUsed = 0;

        for (int g = maxVal; g >= 1; g--) {
            List<Integer> nodes = buckets[g];
            if (nodes == null || nodes.size() < 2) {
                continue;
            }
            int base = nodes.get(0);
            for (int k = 1; k < nodes.size(); k++) {
                if (dsu.union(base, nodes.get(k))) {
                    totalBlocks += g;
                    edgesUsed++;
                    if (edgesUsed == n - 1) {
                        System.out.println(totalBlocks);
                        return;
                    }
                }
            }
        }

        System.out.println(totalBlocks);
    }
}
