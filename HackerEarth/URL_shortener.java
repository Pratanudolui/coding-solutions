import java.io.*;
import java.util.*;

public class TestClass {
    private static boolean isValidUrl(String url) {
        return url.startsWith("http://") || url.startsWith("https://");
    }

    private static boolean isValidKey(String key) {
        int len = key.length();
        if (len < 2 || len > 12) {
            return false;
        }
        for (int i = 0; i < len; i++) {
            if (!Character.isLetterOrDigit(key.charAt(i))) {
                return false;
            }
        }
        return true;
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
        int n = Integer.parseInt(line.trim());

        Map<String, Long> lastSuccessTime = new HashMap<>();
        Set<String> usedKeys = new HashSet<>();
        StringBuilder out = new StringBuilder();

        for (int i = 0; i < n; i++) {
            String qLine = br.readLine();
            while (qLine != null && qLine.trim().isEmpty()) {
                qLine = br.readLine();
            }
            if (qLine == null) {
                break;
            }

            StringTokenizer st = new StringTokenizer(qLine);
            long time = Long.parseLong(st.nextToken());
            String url = st.nextToken();
            String key = st.nextToken();
            String userId = st.nextToken();

            Long prevTime = lastSuccessTime.get(userId);
            boolean rateOk = (prevTime == null) || (time - prevTime >= 5L);
            boolean urlOk = isValidUrl(url);
            boolean keyOk = isValidKey(key);
            boolean uniqueOk = !usedKeys.contains(key);

            if (rateOk && urlOk && keyOk && uniqueOk) {
                usedKeys.add(key);
                lastSuccessTime.put(userId, time);
                out.append("YES\n");
            } else {
                out.append("NO\n");
            }
        }

        System.out.print(out.toString());
    }
}
