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
        String nTok = nextToken();
        if (nTok == null) {
            return;
        }
        int n = Integer.parseInt(nTok);

        PriorityQueue<Long> pq = new PriorityQueue<>();
        StringBuilder out = new StringBuilder();

        for (int i = 0; i < n; i++) {
            String tok = nextToken();
            if (tok == null) {
                break;
            }
            long val = Long.parseLong(tok);
            pq.offer(val);
            if (pq.size() > 3) {
                pq.poll();
            }

            if (pq.size() < 3) {
                out.append("-1\n");
            } else {
                long prod = 1L;
                for (long num : pq) {
                    prod *= num;
                }
                out.append(prod).append('\n');
            }
        }

        System.out.print(out.toString());
    }
}
