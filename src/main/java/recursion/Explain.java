package recursion;

import java.util.Scanner;

public class Explain {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("\nВведите число a: ");
        int start = scanner.nextInt();
        System.out.print("\nВведите число b: ");
        int end = scanner.nextInt();
        System.out.println("\nПростые числа в диапазоне от " + start + " до " + end + ":");

        for (int i = start; i <= end; i++) {
            if (isPrime(i)) {
                System.out.print(i + " ");
            }
        }
    }

    public static boolean isPrime(int n) {
        if (n < 2) return false;

        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }
}

