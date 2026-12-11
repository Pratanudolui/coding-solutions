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

            HashSet<String> brands = new HashSet<>();
            for (int r = 0; r < n; r++) {
                String pTok = nextToken();
                if (pTok == null) {
                    break;
                }
                int p = Integer.parseInt(pTok);
                for (int c = 0; c < p; c++) {
                    String brand = nextToken();
                    if (brand == null) {
                        break;
                    }
                    brands.add(brand);
                }
            }

            out.append(brands.size() >= k ? "Yes" : "No").append('\n');
        }

        System.out.print(out.toString());
    }
}
