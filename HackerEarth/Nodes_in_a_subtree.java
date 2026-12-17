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

    private static String nextToken() throws IOException {
        int c = readByte();
        while (c <= ' ') {
            if (c == -1) return null;
            c = readByte();
        }
        StringBuilder sb = new StringBuilder();
        while (c > ' ') {
            sb.append((char) c);
            c = readByte();
        }
        return sb.toString();
    }

    public static void main(String[] args) throws Exception {
        in = System.in;
        int n = nextInt();
        int q = nextInt();
        if (n == Integer.MIN_VALUE || q == Integer.MIN_VALUE) {
            return;
        }

        String s = nextToken();
        if (s == null) {
            return;
        }

        @SuppressWarnings("unchecked")
        ArrayList<Integer>[] adj = new ArrayList[n + 1];
        for (int i = 1; i <= n; i++) {
            adj[i] = new ArrayList<>();
        }

        for (int i = 0; i < n - 1; i++) {
            int u = nextInt();
            int v = nextInt();
            if (u == Integer.MIN_VALUE || v == Integer.MIN_VALUE) {
                break;
            }
            adj[u].add(v);
            adj[v].add(u);
        }

        int[] parent = new int[n + 1];
        int[] order = new int[n];
        int orderLen = 0;

        int[] stack = new int[n];
        int top = 0;
        stack[top++] = 1;

        while (top > 0) {
            int u = stack[--top];
            order[orderLen++] = u;
            ArrayList<Integer> neighbors = adj[u];
            for (int i = 0; i < neighbors.size(); i++) {
                int nxt = neighbors.get(i);
                if (nxt != parent[u]) {
                    parent[nxt] = u;
                    stack[top++] = nxt;
                }
            }
        }

        int[][] cnt = new int[n + 1][26];
        for (int idx = orderLen - 1; idx >= 0; idx--) {
            int u = order[idx];
            char ch = s.charAt(u - 1);
            if (ch >= 'a' && ch <= 'z') {
                cnt[u][ch - 'a']++;
            }
            int p = parent[u];
            if (p != 0) {
                for (int c = 0; c < 26; c++) {
                    cnt[p][c] += cnt[u][c];
                }
            }
        }

        StringBuilder out = new StringBuilder();
        for (int i = 0; i < q; i++) {
            int u = nextInt();
            String cTok = nextToken();
            if (u == Integer.MIN_VALUE || cTok == null || cTok.isEmpty()) {
                break;
            }
            char c = cTok.charAt(0);
            int ans = (u >= 1 && u <= n && c >= 'a' && c <= 'z') ? cnt[u][c - 'a'] : 0;
            out.append(ans).append('\n');
        }

        System.out.print(out.toString());
    }
}
