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
            String p = nextToken();
            String f = nextToken();
            if (p == null || f == null) {
                break;
            }

            int[] freq = new int[26];
            for (int i = 0; i < f.length(); i++) {
                char ch = f.charAt(i);
                if (ch >= 'a' && ch <= 'z') {
                    freq[ch - 'a']++;
                }
            }

            StringBuilder sorted = new StringBuilder(f.length());
            int pLen = Math.min(26, p.length());
            for (int i = 0; i < pLen; i++) {
                char ch = p.charAt(i);
                if (ch >= 'a' && ch <= 'z') {
                    int count = freq[ch - 'a'];
                    for (int k = 0; k < count; k++) {
                        sorted.append(ch);
                    }
                }
            }

            out.append(sorted).append('\n');
        }

        System.out.print(out.toString());
    }
}
