package function;

import java.util.Scanner;

public class Сondition {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("\nСколько у вас денег: ");
        int sum = scanner.nextInt();


        System.out.println("\nВыберите напиток");
        String a = "\n1) Кофе - 120 pуб";
        String b = "2) Чай - 80 pyб";
        String c = "3) Сок - 100 pyб";
        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
        int x = scanner.nextInt();


        if ((x == 1 && sum < 120) || (x == 2 && sum < 80) || (x == 3 && sum < 100)) {
            System.out.println("Недостаточно средств");
        } else if (x == 1) {
            sum = sum - 120;
            System.out.println("Ваша сдача: " + "" + sum);
        } else if (x == 2) {
            sum = sum - 80;
            System.out.println("Ваша сдача: " +  "" + sum);
        } else if (x == 3) {
            sum = sum - 100;
            System.out.println("Ваша сдача: " + "" + sum);
        }
    }
}
