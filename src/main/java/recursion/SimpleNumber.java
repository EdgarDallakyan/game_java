package recursion;

import java.util.Scanner;

public class SimpleNumber {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println ("\nВведите число: ");
        int n = scanner.nextInt();


        if (n == 0 || n == 1 || n < 0) {
            System.out.println(n + " — не является простым и не является составным числом");
            return;
        }
        if (input(n, 2)) {
            System.out.println(n + " - является простым числом");
        } else {
            System.out.println(n + " - является составным числом");
        }
    }


    public static boolean input(int n, int divisor) {
        if (Math.pow(divisor, 2) > n) { //если квадрат делителя > n значит делителей у n уже не найдётся кроме 1 и самого n
            return true;
        }
        if (n % divisor == 0) {
            return false;
        }
        return input(n, divisor + 1);
    }
}


