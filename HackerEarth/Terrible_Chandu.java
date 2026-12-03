import java.io.*;

public class TestClass {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String tLine = nextNonEmptyLine(br);
        if (tLine == null) {
            return;
        }
        int t = Integer.parseInt(tLine.trim());

        StringBuilder out = new StringBuilder();
        for (int tc = 0; tc < t; tc++) {
            String s = nextNonEmptyLine(br);
            if (s == null) {
                break;
            }
            s = s.trim();
            for (int i = s.length() - 1; i >= 0; i--) {
                out.append(s.charAt(i));
            }
            out.append('\n');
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
