import java.util.Scanner;
import java.util.HashMap;

public class Main {
    static HashMap<Long, Long> memo = new HashMap<>();

    static long solve(long n) {
        if (n <= 1) return n;
        if (memo.containsKey(n)) return memo.get(n);
        long result;
        if (n % 2 != 0) {
            result = 1 + solve((n - 1) / 2);
        } else {
            long a = maxResult(n / 4);
            long b = solve(2 * ((n - 2) / 4));
            result = n / 2 + Math.max(a, b);
        }
        memo.put(n, result);
        return result;
    }

    static long maxResult(long n) {
        if (n <= 1) return n;
        long even = solve(n - n % 2);
        long odd = 1 + maxResult((n - 1) / 2);
        return Math.max(even, odd);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        long n = scanner.nextLong();
        System.out.println(solve(n));
        scanner.close();
    }
}
