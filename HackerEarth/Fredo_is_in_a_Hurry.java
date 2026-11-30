import java.util.Scanner;

public class TestClass {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) {
            return;
        }
        int t = scanner.nextInt();
        StringBuilder out = new StringBuilder();

        while (t-- > 0) {
            long n = scanner.nextLong();
            long x = (long) Math.floor((-3.0 + Math.sqrt(9.0 + 8.0 * (double) n)) / 2.0);
            if (x < 0L) {
                x = 0L;
            }
            if (x > n) {
                x = n;
            }

            // Exact integer check: largest x in [0, n] with x * (x + 3) / 2 <= n
            while (x + 1L <= n && (x + 1L) * (x + 4L) / 2L <= n) {
                x++;
            }
            while (x > 0L && x * (x + 3L) / 2L > n) {
                x--;
            }

            long best = 2L * (n - x);
            long allStairs = n * (n + 1L) / 2L;
            if (allStairs < best) {
                best = allStairs;
            }
            out.append(best).append('\n');
        }

        System.out.print(out.toString());
    }
}
