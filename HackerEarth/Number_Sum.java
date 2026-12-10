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
        String nTok = nextToken();
        if (nTok == null) {
            return;
        }
        int n = Integer.parseInt(nTok);

        int[] arr = new int[n];
        boolean failBit = false;
        for (int i = 0; i < n; i++) {
            String tok = nextToken();
            if (tok == null) {
                break;
            }
            if (failBit) {
                continue;
            }
            long raw = Long.parseLong(tok);
            if (raw > Integer.MAX_VALUE) {
                arr[i] = Integer.MAX_VALUE;
                failBit = true;
            } else if (raw < Integer.MIN_VALUE) {
                arr[i] = Integer.MIN_VALUE;
                failBit = true;
            } else {
                arr[i] = (int) raw;
            }
        }

        int ans = 0;
        for (int i = 0; i < n; i++) {
            boolean[] mp = new boolean[n + 2];
            int mex = 1;
            for (int j = i; j < n; j++) {
                int v = arr[j];
                if (v >= 1 && v <= n) {
                    mp[v] = true;
                }
                while (mex <= n + 1 && mp[mex]) {
                    mex++;
                }
                ans += mex;
            }
        }

        System.out.println(ans);
    }
}
