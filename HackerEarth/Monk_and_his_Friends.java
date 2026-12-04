import java.io.*;
import java.util.*;

public class TestClass {
    private static BufferedReader br;
    private static StringTokenizer st;

    private static String nextToken() throws IOException {
        while (st == null || !st.hasMoreTokens()) {
            String line = br.readLine();
            if (line == null) {
                return null;
            }
            line = line.trim();
            if (!line.isEmpty()) {
                st = new StringTokenizer(line);
            }
        }
        return st.nextToken();
    }

    public static void main(String[] args) throws Exception {
        br = new BufferedReader(new InputStreamReader(System.in));
        String tTok = nextToken();
        if (tTok == null) {
            return;
        }
        int t = Integer.parseInt(tTok);

        StringBuilder out = new StringBuilder();
        for (int tc = 0; tc < t; tc++) {
            String nTok = nextToken();
            String mTok = nextToken();
            if (nTok == null || mTok == null) {
                break;
            }
            int n = Integer.parseInt(nTok);
            int m = Integer.parseInt(mTok);

            HashSet<Long> seen = new HashSet<>(Math.max(16, (n + m) * 2));
            for (int i = 0; i < n; i++) {
                String tok = nextToken();
                if (tok == null) {
                    break;
                }
                seen.add(Long.parseLong(tok));
            }

            for (int j = 0; j < m; j++) {
                String tok = nextToken();
                if (tok == null) {
                    break;
                }
                long x = Long.parseLong(tok);
                if (seen.contains(x)) {
                    out.append("YES\n");
                } else {
                    out.append("NO\n");
                }
                seen.add(x);
            }
        }

        System.out.print(out.toString());
    }
}
