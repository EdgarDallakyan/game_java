package function;

import java.util.Scanner;

public class QuadraticEquation {

    public static double discriminant(double a, double b, double c) {
        double dis = Math.pow(b, 2) - 4 * a * c;
        return dis;
    }

    public static void rootEquation(double a, double b, double dis) {
        if (a == 0) {
            System.out.println("Уравнение не квадратное");
        } else if (dis > 0) {
            double root1 = (-b - Math.sqrt(dis)) / (2 * a);
            double root2 = (-b + Math.sqrt(dis)) / (2 * a);
            System.out.println("Корни уравнения: root1 = " + root1 + ", root2 = " + root2);
        } else if (dis == 0) {
            double root3 = (-b / (2 * a));
            System.out.println("Корень уравнения root3: " + root3);
        } else {
            System.out.println("Корней нет, dis < 0");
        }
    }


    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        double a, b, c;
        System.out.print("Введите число a: ");
        a = scanner.nextDouble();
        System.out.print("Введите число b: ");
        b = scanner.nextDouble();
        System.out.print("Введите число c: ");
        c = scanner.nextDouble();

        double dis = discriminant(a, b, c);
        rootEquation(a, b, dis);
    }
}



