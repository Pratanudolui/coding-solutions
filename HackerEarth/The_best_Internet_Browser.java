import java.io.*;

public class TestClass {
    private static boolean isVowel(char c) {
        return c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u';
    }

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = br.readLine();
        while (line != null && line.trim().isEmpty()) {
            line = br.readLine();
        }
        if (line == null) {
            return;
        }

        int tc = Integer.parseInt(line.trim());
        StringBuilder out = new StringBuilder();

        for (int i = 0; i < tc; i++) {
            String url = br.readLine();
            while (url != null && url.trim().isEmpty()) {
                url = br.readLine();
            }
            if (url == null) {
                break;
            }
            url = url.trim();

            int totalLen = url.length();
            int consonants = 0;
            int end = totalLen - 4;
            for (int j = 4; j < end; j++) {
                if (!isVowel(url.charAt(j))) {
                    consonants++;
                }
            }

            int typed = consonants + 4; // non-vowels in name + ".com"
            out.append(typed).append('/').append(totalLen).append('\n');
        }

        System.out.print(out.toString());
    }
}
