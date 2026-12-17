import java.util.Scanner;

public class task4 {
    static long calls = 0;

    static long G(int n, long p, long q) {
        calls++;
        if (n == 0) {
            return p;
        }
        if (n == 1) {
            return q;
        }
        return G(n - 1, p, q) + G(n - 2, p, q);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter p, q, n: ");
        long p = sc.nextLong();
        long q = sc.nextLong();
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("Error: n must be non-negative.");
            return;
        }

        calls = 0;
        long result = G(n, p, q);
        System.out.println("G(" + n + ") = " + result + " (calls: " + calls + ")");
    }
}
