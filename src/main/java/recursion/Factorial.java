package recursion;

import java.util.Scanner;


public class Factorial {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("\nВведите число: ");
        int n = scanner.nextInt();
        int factorial = input(n);
        System.out.println("\nФакториал числа " + n + " = " + factorial);
    }

    public static int input(int n) {
        if (n == 1) {
            return 1;
        }
        return n * input(n - 1);
    }
}




