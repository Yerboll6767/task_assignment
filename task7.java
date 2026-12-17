import java.util.Scanner;

public class task7 {
    static long calls = 0;

    static void generateBrackets(int n, int open, int close, String current) {
        calls++;
        if (current.length() == 2 * n) {
            System.out.println(current);
            return;
        }
        if (open < n) {
            generateBrackets(n, open + 1, close, current + "(");
        }
        if (close < open) {
            generateBrackets(n, open, close + 1, current + ")");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of pairs n: ");
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("Error: n must be non-negative.");
            return;
        }

        calls = 0;
        if (n == 0) {
            calls = 1;
            System.out.println("(empty string)");
        } else {
            generateBrackets(n, 0, 0, "");
        }
        System.out.println("Total calls: " + calls);
    }
}
