import java.util.Scanner;

public class task2 {
    static long calls = 0;

    static int findMax(int[] arr, int n) {
        calls++;
        if (n == 1) {
            return arr[0];
        }
        int prevMax = findMax(arr, n - 1);
        return Math.max(prevMax, arr[n - 1]);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size n: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Error: array must not be empty.");
            return;
        }

        int[] arr = new int[n];
        System.out.print("Enter " + n + " elements: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        calls = 0;
        int maxVal = findMax(arr, n);
        System.out.println("Max: " + maxVal);
        System.out.println("Calls: " + calls);
    }
}

