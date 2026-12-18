import java.io.*;
import java.util.*;

public class TestClass {
    private static final String[] MONTHS = {
        "January", "February", "March", "April", "May", "June",
        "July", "August", "September", "October", "November", "December"
    };

    private static final int[] DAYS_IN_MONTH = {
        31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31
    };

    private static boolean isLeapYear(int year) {
        return (year % 400 == 0) || (year % 4 == 0 && year % 100 != 0);
    }

    private static int monthIndex(String month) {
        for (int i = 0; i < MONTHS.length; i++) {
            if (MONTHS[i].equals(month)) {
                return i;
            }
        }
        return -1;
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
        int t = Integer.parseInt(line.trim());

        StringBuilder out = new StringBuilder();
        for (int tc = 0; tc < t; tc++) {
            String dateLine = br.readLine();
            while (dateLine != null && dateLine.trim().isEmpty()) {
                dateLine = br.readLine();
            }
            if (dateLine == null) {
                break;
            }

            StringTokenizer st = new StringTokenizer(dateLine.trim());
            int day = Integer.parseInt(st.nextToken());
            String month = st.nextToken();
            int year = Integer.parseInt(st.nextToken());

            int mIdx = monthIndex(month);
            if (day > 1) {
                out.append(day - 1).append(' ').append(month).append(' ').append(year).append('\n');
            } else if (mIdx > 0) {
                int prevIdx = mIdx - 1;
                int prevDay = (prevIdx == 1 && isLeapYear(year)) ? 29 : DAYS_IN_MONTH[prevIdx];
                out.append(prevDay).append(' ').append(MONTHS[prevIdx]).append(' ').append(year).append('\n');
            } else {
                out.append("31 December ").append(year - 1).append('\n');
            }
        }

        System.out.print(out.toString());
    }
}
