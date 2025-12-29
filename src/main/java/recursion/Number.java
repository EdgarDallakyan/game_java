package recursion;

import java.util.Scanner;

public class Number {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println ("\nВведите число a: ");
        int start = scanner.nextInt();
        System.out.println("\nВведите число b: ");
        int end = scanner.nextInt();
        System.out.println("\nПростые числа в диапазоне от a до b: ");
        range(start, end);
    }

    public static int range(int start, int end) {
        if (start == end)
            return start;
        if (isPrime(start,  2)) {
            System.out.print(start + " ");
        } if (start < end) {
            return range(start + 1, end);
        } else {
            return range(start - 1, end);
        }
    }

    public static boolean isPrime(int n, int divisor) {
        if (n == 0 || n == 1 || n < 0) {
            return false;
        }
        if (Math.pow(divisor, 2) > n) {
            return true;
        }
        if (n % divisor == 0) {
            return false;
        }
        return isPrime(n, divisor + 1);
    }
}





