import java.io.*;
import java.util.*;

public class TestClass {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = null;

        String firstLine = nextNonEmptyLine(br);
        if (firstLine == null) {
            return;
        }
        st = new StringTokenizer(firstLine);
        int t = Integer.parseInt(st.nextToken());

        StringBuilder out = new StringBuilder();
        for (int tc = 0; tc < t; tc++) {
            while (st == null || !st.hasMoreTokens()) {
                String line = nextNonEmptyLine(br);
                if (line == null) {
                    break;
                }
                st = new StringTokenizer(line);
            }
            if (st == null || !st.hasMoreTokens()) {
                break;
            }

            long n = Long.parseLong(st.nextToken());
            if (n < 3L) {
                out.append("-1\n");
            } else {
                long g = n / 3L;
                out.append(g).append(' ')
                   .append(2L * g).append(' ')
                   .append(3L * g).append('\n');
            }
        }

        System.out.print(out.toString());
    }

    private static String nextNonEmptyLine(BufferedReader br) throws IOException {
        String line = br.readLine();
        while (line != null && line.trim().isEmpty()) {
            line = br.readLine();
        }
        return line;
    }
}
