package function;

import java.util.Scanner;

public class Function {

    public static double squareArea(double a) {
        double square = Math.pow(a, 2);
        return square;
    }

    public static int squareRectangle(int a, int b) {
        int square = a * b;
        return square;
    }

    public static int squareTrapezoid(int a, int b, int h) {
        int square = (a + b) / 2 * h;
        return square;
    }

    public static double squareCircle(double r) {
        double square = Math.PI * r;
        return square;
    }

    public static double squareTriangle(double a) {
        double square = Math.pow(a, 2) * Math.sqrt(3) / 4;
        return square;
    }

    public static double squareHexagon(double a) {
        double square = 3 * Math.pow(a, 2) * Math.sqrt(3) / 2;
        return square;
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("\nВыберете фигуру для расчёта площади: \n" +
                    "\nКвадрат --> 1 \nПрямоугольник --> 2 \nТрапеция --> 3 \nКруг --> 4 " +
                    "\nРавносторонний треугольник --> 5, " +
                    "\nШестиугольник --> 6, \nВыход -> 0 \n");
            Scanner scanner = new Scanner(System.in);

            int input = check(scanner);
            System.out.println("\nВы ввели число: " + input);

            if (input == 0) {
                System.out.println("\nВыход из программы. ");
                return;
            } else if (input == 1) {
                System.out.println("\nВведите значение 'a' для расчета площади квадрата: ");
                double answer = scanner.nextDouble();
                double rsl = squareArea(answer);
                System.out.println("Площадь квадрата равна: " + rsl);
            } else if (input == 2) {
                System.out.println("\nВведите значение a и b для расчета площади прямоугольника: ");
                int answerA = scanner.nextInt();
                int answerB = scanner.nextInt();
                int rsl2 = squareRectangle(answerA, answerB);
                System.out.println("Площадь прямоугольника равна: " + rsl2);
            } else if (input == 3) {
                System.out.println("\nВведите значение a, b и h для расчета площади трапеции: ");
                int answerA6 = scanner.nextInt();
                int answerB6 = scanner.nextInt();
                int answerC6 = scanner.nextInt();
                int rsl3 = squareTrapezoid(answerA6, answerB6, answerC6);
                System.out.println("Площадь трапеции равна: " + rsl3);
            } else if (input == 4) {
                System.out.println("\nВведите значение R для расчета площади круга: ");
                double answerA7 = scanner.nextDouble();
                double rsl4 = squareCircle(answerA7);
                System.out.println("Площадь круга равна: " + rsl4);
            } else if (input == 5) {
                System.out.println("\nВведите значение a для расчета площади равностороннего треугольника: ");
                double answerA4 = scanner.nextDouble();
                double rsl6 = squareTriangle(answerA4);
                System.out.println("Площадь равностороннего треугольника равна: " + rsl6);
            } else if (input == 6) {
                System.out.println("\nВведите значение a для расчета площади правильного шестиугольника: ");
                double answerA5 = scanner.nextDouble();
                double rsl7 = squareHexagon(answerA5);
                System.out.println("Площадь правильного шестиугольника равна: " + rsl7);
            }
        }
    }

    public static int check(Scanner scanner) {
        System.out.print("Введите число: ");

        if (scanner.hasNextInt()) {
            return scanner.nextInt();
        } else {
            System.out.println("\nОшибка! Введите только  1 - 6 или 0 для выхода из программы");
            scanner.nextLine();
            return check(scanner);
        }
    }
}