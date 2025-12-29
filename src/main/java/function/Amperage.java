package function;

import java.util.Scanner;

public class Amperage {

    public static double electric(double u, double i) {
        double p = u * i;
        return p;
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("\nВыберите устройство для расчёта мощности в ваттах");
        String a = "\n1) Чайник ";
        String b = "2) Утюг";
        String c = "3) Лампочка";
        String d = "4) Фен";
        String e = "5) Обогреватель";
        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
        System.out.println(d);
        System.out.println(e);
        int choice = scanner.nextInt();

        if (choice == 1) {
            double rsl = electric(220, 8);
            System.out.println(a + " потребляет " + rsl + " Вт энергии");
        } else if (choice == 2) {
            double rsl = electric(220, 5);
            System.out.println(b + " потребляет " + rsl + " Вт энергии");
        } else if (choice == 3) {
            double rsl = electric(220, 0.5);
            System.out.println(c + " потребляет " + rsl + " Вт энергии");
        } else if (choice == 4) {
            double rsl = electric(220, 4);
            System.out.println(d + " потребляет " + rsl + " Вт энергии");
        } else if (choice == 5) {
            double rsl = electric(220, 10);
            System.out.println(e + " потребляет " + rsl + " Вт энергии");
        } else {
            System.out.println("Такого варианта нет» и завершить программу");
        }
        scanner.close();
    }
}





