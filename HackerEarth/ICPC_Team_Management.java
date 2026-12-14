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
            st = new StringTokenizer(line);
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
            String kTok = nextToken();
            if (nTok == null || kTok == null) {
                break;
            }
            int n = Integer.parseInt(nTok);
            int k = Integer.parseInt(kTok);

            int[] freq = new int[105];
            for (int i = 0; i < n; i++) {
                String name = nextToken();
                if (name == null) {
                    break;
                }
                int len = name.length();
                if (len >= 0 && len < freq.length) {
                    freq[len]++;
                }
            }

            boolean possible = true;
            for (int len = 1; len <= 100; len++) {
                if (freq[len] % k != 0) {
                    possible = false;
                    break;
                }
            }

            out.append(possible ? "Possible" : "Not possible").append('\n');
        }

        System.out.print(out.toString());
    }
}
