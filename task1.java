import java.util.Scanner;

public class task1 {
    static long calls = 0;

    static int sumOfDigits(int n, int b) {
        calls++;
        if (n < 0) {
            return sumOfDigits(-n, b);
        }
        if (n == 0) {
            return 0;
        }
        return (n % b) + sumOfDigits(n / b, b);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n and base b: ");
        int n = sc.nextInt();
        int b = sc.nextInt();

        if (b < 2 || b > 36) {
            System.out.println("Error: base b must be between 2 and 36.");
            return;
        }

        calls = 0;
        int result = sumOfDigits(n, b);
        System.out.println("Result: " + result);
        System.out.println("Calls: " + calls);
    }
}
