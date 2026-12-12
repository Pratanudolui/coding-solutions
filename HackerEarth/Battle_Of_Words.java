import java.io.*;

public class TestClass {
    private static String nextNonEmptyLine(BufferedReader br) throws IOException {
        String line;
        while ((line = br.readLine()) != null) {
            if (!line.trim().isEmpty()) {
                return line;
            }
        }
        return null;
    }

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String tLine = nextNonEmptyLine(br);
        if (tLine == null) {
            return;
        }
        int t = Integer.parseInt(tLine.trim());

        StringBuilder out = new StringBuilder();
        for (int tc = 0; tc < t; tc++) {
            String alice = nextNonEmptyLine(br);
            String bob = nextNonEmptyLine(br);
            if (alice == null || bob == null) {
                break;
            }

            int[] cntA = new int[26];
            int[] cntB = new int[26];

            for (int i = 0; i < alice.length(); i++) {
                char ch = alice.charAt(i);
                if (ch >= 'a' && ch <= 'z') {
                    cntA[ch - 'a']++;
                }
            }

            for (int i = 0; i < bob.length(); i++) {
                char ch = bob.charAt(i);
                if (ch >= 'a' && ch <= 'z') {
                    cntB[ch - 'a']++;
                }
            }

            long aliceLeft = 0L;
            long bobLeft = 0L;
            for (int c = 0; c < 26; c++) {
                if (cntA[c] > cntB[c]) {
                    aliceLeft += (cntA[c] - cntB[c]);
                } else if (cntB[c] > cntA[c]) {
                    bobLeft += (cntB[c] - cntA[c]);
                }
            }

            if (aliceLeft > 0L && bobLeft == 0L) {
                out.append("You win some.").append('\n');
            } else if (bobLeft > 0L && aliceLeft == 0L) {
                out.append("You lose some.").append('\n');
            } else {
                out.append("You draw some.").append('\n');
            }
        }

        System.out.print(out.toString());
    }
}
