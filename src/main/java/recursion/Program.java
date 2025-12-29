package recursion;

import java.util.Scanner;

public class Program{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println ("\nВведите число: ");
        int answer = scanner.nextInt();
        System.out.println("\nВыведенные числа ");
        input(answer);
    }

    public static void input(int n) {
        if (n >= 1) {
            input(n - 1);
            System.out.println(n);
        }
    }
}

//от 1 до введенного