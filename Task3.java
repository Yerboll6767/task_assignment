import java.util.Scanner;

public class Task3 {
    static long linearCalls = 0;
    static long fastCalls = 0;

    static long modPowLinear(long a, long n, long m) {
        linearCalls++;
        if (n == 0) {
            return 1 % m;
        }
        return (a % m * modPowLinear(a, n - 1, m)) % m;
    }

    static long modPowFast(long a, long n, long m) {
        fastCalls++;
        if (n == 0) {
            return 1 % m;
        }
        long half = modPowFast(a, n / 2, m);
        long res = (half * half) % m;
        if (n % 2 == 1) {
            res = (res * (a % m)) % m;
        }
        return res;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a, n, m: ");
        long a = sc.nextLong();
        long n = sc.nextLong();
        long m = sc.nextLong();

        if (m <= 0) {
            System.out.println("Error: m must be positive.");
            return;
        }
        if (n < 0) {
            System.out.println("Error: n must be non-negative.");
            return;
        }

        linearCalls = 0;
        long r1 = modPowLinear(a, n, m);
        System.out.println("Linear result: " + r1 + " (calls: " + linearCalls + ")");

        fastCalls = 0;
        long r2 = modPowFast(a, n, m);
        System.out.println("Fast result: " + r2 + " (calls: " + fastCalls + ")");
    }
}
