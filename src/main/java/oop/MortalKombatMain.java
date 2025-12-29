package oop;


import java.util.Random;
import java.util.Scanner;

public class MortalKombatMain {

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        System.out.println("\n=== ДОБРО ПОЖАЛОВАТЬ В ИГРУ MORTAL KOMBAT ===");

        System.out.println("\n=== Выбор персонажа 1 ===");
        Character p1 = chooseCharacter(in);

        System.out.println("\n=== Выбор персонажа 2 ===");
        Character p2 = chooseCharacter(in); // Игрок 2 выбирает героя

        System.out.println("\nБОЙ НАЧИНАЕТСЯ!");
        System.out.println(p1.name + " VS " + p2.name);
        System.out.println("----------------------------");


        while (p1.xp > 0 && p2.xp > 0) {

            System.out.println("Ход игрока: " + p1.name);
            makeMove(in, p1, p2); // Игрок 1 совершает действие

            // Здесь мы проверяем не закончилась ли жизнь у игрока 2
            if (p2.xp <= 0) {
                System.out.println(p2.name + " проиграл бой!");
                break; // Выходим из цикла, бой закончен
            }

            // Ход игрока 2
            System.out.println("Ход игрока: " + p2.name);
            makeMove(in, p2, p1); // Игрок 2 совершает действие

            // Здесь мы проверяем не закончилась ли жизнь у игрока 1
            if (p1.xp <= 0) {
                System.out.println(p1.name + " проиграл бой!");
                break;
            }
        }

        System.out.println("\n=== Бой завершён ===");
    }


    private static Character chooseCharacter(Scanner in) {

        // цикл тут нужен пока пользователь не введёт корректный вариант
        while (true) {
            System.out.println("1. Noob Saibot");
            System.out.println("2. Sub-Zero");
            System.out.println("3. Johnny Cage");
            System.out.println("4. Scorpion");
            System.out.println("5. Liu Kang");
            System.out.println("6. Raiden");

            System.out.print("Выбери героя: ");
            int n = in.nextInt();

            // проверяем выбора игрока
            if (n == 1) {
                return new NoobSaibot("Noob Saibot", 150, 30, 15, 10, 20, 18, 60);
            }
            if (n == 2) {
                return new SubZero("Sub-Zero", 160, 40, 12, 12, 22, 20, 65);
            }
            if (n == 3) {
                return new JohnnyCage("Johnny Cage", 140, 35, 18, 16, 15, 13, 75);
            }
            if (n == 4) {
                return new Scorpion("Scorpion", 130, 38, 20, 15, 12, 50, 70);
            }
            if (n == 5) {
                return new LiuKang("Liu Kang", 145, 32, 18, 20, 18, 48, 90);
            }
            if (n == 6) {
                return new Raiden("Raiden", 180, 28, 16, 22, 20, 55, 88);
            }
            System.out.println("Такого варианта нет. Попробуй ещё раз.\n"); // Если введено неверное число, цикл повторяется
        }
    }


    private static void makeMove(Scanner in, Character attacker, Character defender) {

        System.out.println("\nВыбери действие:");
        System.out.println("\n1. Обычная атака");
        System.out.println("2. Супер удар");
        System.out.print("\nВвод: ");

        int act = in.nextInt();

        //Обычная атака
        if (act == 1) {

            int kick;

            while (true) {
                System.out.println("\nВыбери тип удара:");
                System.out.println("0. Правая рука");
                System.out.println("1. Левая рука");
                System.out.println("2. Правая нога");
                System.out.println("3. Левая нога");

                kick = in.nextInt();

                if (kick >= 0 && kick <= 3) {
                    break;
                } else {
                    System.out.println("Ошибка! Введите число от 0 до 3");
                }
            }

            //блок ставится рандомно
            Random random = new Random();
            boolean block = random.nextBoolean();

            if (block) {
                System.out.println("Противник поставил блок!");
            } else {
                System.out.println("Противник НЕ блокировал.");
            }

            attacker.attack(defender, kick, block);

        } else if (act == 2) {
            attacker.superAttack(defender); // супер удар
        } else {
            System.out.println("Неверная команда.");
        }
    }
}
