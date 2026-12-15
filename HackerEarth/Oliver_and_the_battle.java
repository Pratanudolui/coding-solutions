import java.io.*;

public class TestClass {
    private static final byte[] BUF = new byte[1 << 16];
    private static int bufHead = 0, bufTail = 0;
    private static InputStream in;

    private static final int[] DR = {-1, -1, -1, 0, 0, 1, 1, 1};
    private static final int[] DC = {-1, 0, 1, -1, 1, -1, 0, 1};

    private static int readByte() throws IOException {
        if (bufHead >= bufTail) {
            bufHead = 0;
            bufTail = in.read(BUF, 0, BUF.length);
            if (bufTail <= 0) return -1;
        }
        return BUF[bufHead++];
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
        int tVal = nextInt();
        if (tVal == Integer.MIN_VALUE) {
            return;
        }
        int t = tVal;

        StringBuilder out = new StringBuilder();
        for (int tc = 0; tc < t; tc++) {
            int n = nextInt();
            int m = nextInt();
            if (n == Integer.MIN_VALUE || m == Integer.MIN_VALUE) {
                break;
            }

            byte[][] grid = new byte[n][m];
            for (int r = 0; r < n; r++) {
                for (int c = 0; c < m; c++) {
                    int val = nextInt();
                    grid[r][c] = (byte) (val == 1 ? 1 : 0);
                }
            }

            int[] queue = new int[n * m];
            int troops = 0;
            int maxKill = 0;

            for (int r = 0; r < n; r++) {
                for (int c = 0; c < m; c++) {
                    if (grid[r][c] == 1) {
                        troops++;
                        grid[r][c] = 0;
                        int qHead = 0;
                        int qTail = 0;
                        queue[qTail++] = r * m + c;

                        while (qHead < qTail) {
                            int cur = queue[qHead++];
                            int cr = cur / m;
                            int cc = cur % m;

                            for (int d = 0; d < 8; d++) {
                                int nr = cr + DR[d];
                                int nc = cc + DC[d];
                                if (nr >= 0 && nr < n && nc >= 0 && nc < m && grid[nr][nc] == 1) {
                                    grid[nr][nc] = 0;
                                    queue[qTail++] = nr * m + nc;
                                }
                            }
                        }

                        if (qTail > maxKill) {
                            maxKill = qTail;
                        }
                    }
                }
            }

            out.append(troops).append(' ').append(maxKill).append('\n');
        }

        System.out.print(out.toString());
    }
}
