import java.io.*;
import java.util.*;

public class TestClass {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String nLine = br.readLine();
        while (nLine != null && nLine.trim().isEmpty()) {
            nLine = br.readLine();
        }
        if (nLine == null) {
            return;
        }
        int n = Integer.parseInt(nLine.trim());

        String s = br.readLine();
        while (s != null && s.trim().isEmpty()) {
            s = br.readLine();
        }
        if (s == null) {
            return;
        }
        s = s.trim();
        n = Math.min(n, s.length());

        int[][] nextPos = new int[n + 1][26];
        Arrays.fill(nextPos[n], -1);
        for (int i = n - 1; i >= 0; i--) {
            System.arraycopy(nextPos[i + 1], 0, nextPos[i], 0, 26);
            nextPos[i][s.charAt(i) - 'a'] = i;
        }

        boolean[] used = new boolean[26];
        StringBuilder ans = new StringBuilder();
        int pos = 0;

        while (pos < n) {
            boolean picked = false;
            for (int c = 25; c >= 0; c--) {
                if (used[c]) {
                    continue;
                }
                int idx = nextPos[pos][c];
                if (idx != -1) {
                    ans.append((char) ('a' + c));
                    used[c] = true;
                    pos = idx + 1;
                    picked = true;
                    break;
                }
            }
            if (!picked) {
                break;
            }
        }

        System.out.println(ans.toString());
    }
}
