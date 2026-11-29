import java.io.*;

public class TestClass {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String s = br.readLine();
        while (s != null && s.trim().isEmpty()) {
            s = br.readLine();
        }
        if (s == null) return;
        s = s.trim();

        String kLine = br.readLine();
        while (kLine != null && kLine.trim().isEmpty()) {
            kLine = br.readLine();
        }
        if (kLine == null) return;
        int k = Integer.parseInt(kLine.trim());

        int n = s.length();
        if (k > n) k = n;

        int[] freq = new int[26];
        int r = 0;
        int inWindow = 0;
        StringBuilder ans = new StringBuilder(n);

        for (int step = 0; step < n; step++) {
            while (inWindow < k && r < n) {
                freq[s.charAt(r) - 'a']++;
                r++;
                inWindow++;
            }

            for (int c = 0; c < 26; c++) {
                if (freq[c] > 0) {
                    ans.append((char) ('a' + c));
                    freq[c]--;
                    inWindow--;
                    break;
                }
            }
        }

        System.out.println(ans.toString());
    }
}
