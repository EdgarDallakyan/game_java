package millionaire;

import java.util.Scanner;

public class Game {

    static boolean usedFifty = false;
    static boolean usedVoting = false;

    static boolean usedMistake = false;

    static boolean mistakeActive = false;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int money = 0;
        int safeMoney = 0;


        System.out.println("\nДобро пожаловать в игру: Кто хочет стать миллионером!");
        System.out.println("-------------------------------------------------------");


        System.out.println("\nВопрос 1. Какой Фрукт желтый: ");
        String a, b, c, d;
        a = "Клубника";
        b = "Яблоко";
        c = "Банан";
        d = "Арбуз";
        System.out.println("\nВы можете использовать подсказки 50/50: введите 50," +
                " помощь зала: введите 99, Право на ошибку: введите 77");
        System.out.println("\nВведите ответ 1 - 4");
        System.out.println("\n1) " + a);
        System.out.println("2) " + b);
        System.out.println("3) " + c);
        System.out.println("4) " + d);
        System.out.print("\nВаш ответ: ");
        int correct = 3;


        if (!scanner.hasNextInt()) {
            System.out.println("\nОшибка! Нужно вводить ответ 1 - 4 или вводить 50, 99, 77 для использования подсказок");
            System.out.println("\nВведите ответ:");
            scanner.next();
        }
        int answer = scanner.nextInt();
        answer = proverka(answer, scanner);
        if (answer == 50) {
            useFifty(correct, a, b, c, d);
            System.out.print("\nВведите ваш окончательный ответ: ");
            answer = scanner.nextInt();
        }
        if (answer == 99) {
            usedVoting(correct, a, b, c, d);
            System.out.print("\nВведите ответ: ");
            answer = scanner.nextInt();
        }
        if (answer == 77) {
            useMistake(correct, scanner);
            System.out.print("\nВведите ответ: ");
            answer = scanner.nextInt();
        }
        if (answer != correct && mistakeActive) {
            System.out.println("\nОтвет неверный, но у вас есть право на ошибку! Попробуйте снова:");
            mistakeActive = false;
            answer = scanner.nextInt();
        }
        if (answer == correct) {
            money += 100;
            System.out.println("\nОтвет Правильный! Ваш выигрыш: " + money + " ₽");
            mistakeActive = false;
        } else if (answer != correct) {
            money = 0;
            System.out.println("\nОтвет неправильный! Вы проиграли. Ваш выигрыш: " + money + " ₽");
            return;
        }

        System.out.println("\nВопрос 2. Кто такой Пушкин: ");
        String a1, b1, c1, d1;
        a1 = "Астронавт";
        b1 = "Шахтер";
        c1 = "Писатель";
        d1 = "Футболист";
        System.out.println("\nВы можете использовать подсказки 50/50: введите 50," +
                " помощь зала: введите 99, Право на ошибку: введите 77");
        System.out.println("\n1) " + a1);
        System.out.println("2) " + b1);
        System.out.println("3) " + c1);
        System.out.println("4) " + d1);
        System.out.print("\nВаш ответ: ");
        int correct1 = 3;

        if (!scanner.hasNextInt()) {
            System.out.println("\nОшибка! Нужно вводить ответ 1 - 4 или вводить 50, 99, 77 для использования подсказок");
            System.out.println("\nВведите ответ:");
            scanner.next();
        }
        int answer1 = scanner.nextInt();
        answer1 = proverka(answer1, scanner);
        if (answer1 == 50) {
            useFifty(correct1, a1, b1, c1, d1);
            System.out.print("\nВведите ваш окончательный ответ: ");
            answer1 = scanner.nextInt();
        }
        if (answer1 == 99) {
            usedVoting(correct1, a1, b1, c1, d1);
            System.out.print("\nВведите ответ: ");
            answer1 = scanner.nextInt();
        }
        if (answer1 == 77) {
            useMistake(correct1, scanner);
            System.out.print("\nВведите ответ: ");
            answer1 = scanner.nextInt();
        }
        if (answer1 != correct1 && mistakeActive) {
            System.out.println("\nОтвет неверный, но у вас есть право на ошибку! Попробуйте снова:");
            mistakeActive = false;
            answer1 = scanner.nextInt();
        }
        if (answer1 == correct1) {
            money += 400;
            System.out.println("\nОтвет правильный! Ваш выигрыш: " + money + " ₽");
        } else if (answer1 != correct1) {
            money = 0;
            System.out.println("\nОтвет неправильный! Вы проиграли. Ваш выигрыш: " + money + " ₽");
            return;
        }

        System.out.println("\nВопрос 3. Как называется столица Франции?");
        String a2, b2, c2, d2;
        a2 = "Париж";
        b2 = "Москва";
        c2 = "Антананариву";
        d2 = "Канберра";
        System.out.println("\nВы можете использовать подсказки 50/50: введите 50," +
                " помощь зала: введите 99, Право на ошибку: введите 77");
        System.out.println("\n1) " + a2);
        System.out.println("2) " + b2);
        System.out.println("3) " + c2);
        System.out.println("4) " + d2);
        System.out.print("\nВаш ответ: ");
        int correct2 = 1;

        if (!scanner.hasNextInt()) {
            System.out.println("\nОшибка! Нужно вводить ответ 1 - 4 или вводить 50, 99, 77 для использования подсказок");
            System.out.println("\nВведите ответ:");
            scanner.next();
        }
        int answer2= scanner.nextInt();
        answer2 = proverka(answer2, scanner);
        if (answer2 == 50) {
            useFifty(correct2, a2, b2, c2, d2);
            System.out.print("\nВведите ваш окончательный ответ: ");
            answer2 = scanner.nextInt();
        }
        if (answer2 == 99) {
            usedVoting(correct2, a2, b2, c2, d2);
            System.out.print("\nВведите ответ: ");
            answer2 = scanner.nextInt();
        }
        if (answer2 == 77) {
            useMistake(correct2, scanner);
            System.out.print("\nВведите ответ: ");
            answer2 = scanner.nextInt();
        }
        if (answer2 != correct2 && mistakeActive) {
            System.out.println("\nОтвет неверный, но у вас есть право на ошибку! Попробуйте снова:");
            mistakeActive = false;
            answer2 = scanner.nextInt();
        }
        if (answer2 == correct2) {
            money += 500;
            System.out.println("\nОтвет правильный! Ваш выигрыш: " + money + " ₽");
        } else if (answer2 != correct2) {
            money = 0;
            System.out.println("\nОтвет неправильный! Вы проиграли. Ваш выигрыш: " + money + " ₽");
            return;
        }


        System.out.println("\nВопрос 4. Как называется наука о звёздах и планетах?");
        String a3, b3, c3, d3;
        a3 = "Антропология";
        b3 = "Астрономия";
        c3 = "Метеорология";
        d3 = "Геология";
        System.out.println("\nВы можете использовать подсказки 50/50: введите 50," +
                " помощь зала: введите 99, Право на ошибку: введите 77");
        System.out.println("\n1) " + a3);
        System.out.println("2) " + b3);
        System.out.println("3) " + c3);
        System.out.println("4) " + d3);
        System.out.print("\nВаш ответ: ");
        int correct3 = 2;

        if (!scanner.hasNextInt()) {
            System.out.println("\nОшибка! Нужно вводить ответ 1 - 4 или вводить 50, 99, 77 для использования подсказок");
            System.out.println("\nВведите ответ:");
            scanner.next();
        }
        int answer3= scanner.nextInt();
        answer3 = proverka(answer3, scanner);
        if (answer3 == 50) {
            useFifty(correct3, a3, b3, c3, d3);
            System.out.print("\nВведите ваш окончательный ответ: ");
            answer3 = scanner.nextInt();
        }
        if (answer3 == 99) {
            usedVoting(correct3, a3, b3, c3, d3);
            System.out.print("\nВведите ответ: ");
            answer3 = scanner.nextInt();
        }
        if (answer3 == 77) {
            useMistake(correct3, scanner);
            System.out.print("\nВведите ответ: ");
            answer3 = scanner.nextInt();
        }
        if (answer3 != correct3 && mistakeActive) {
            System.out.println("\nОтвет неверный, но у вас есть право на ошибку! Попробуйте снова:");
            mistakeActive = false;
            answer3 = scanner.nextInt();
        }
        if (answer3 == correct3) {
            money += 1000;
            System.out.println("\nОтвет правильный! Ваш выигрыш: " + money + " ₽");
        } else if (answer3 != correct3) {
            money = 0;
            System.out.println("\nОтвет неправильный! Вы проиграли. Ваш выигрыш: " + money + " ₽");
            return;
        }

        System.out.println("\nВопрос 5. Какая планета известна своими кольцами?");
        String a4, b4, c4, d4;
        a4 = "Марс";
        b4 = "Сатурн";
        c4 = "Юпитер";
        d4 = "Уран";
        System.out.println("\nВы можете использовать подсказки 50/50: введите 50," +
                " помощь зала: введите 99, Право на ошибку: введите 77");
        System.out.println("\n1) " + a4);
        System.out.println("2) " + b4);
        System.out.println("3) " + c4);
        System.out.println("4) " + d4);
        System.out.print("\nВаш ответ: ");
        int correct4 = 2;

        if (!scanner.hasNextInt()) {
            System.out.println("\nОшибка! Нужно вводить ответ 1 - 4 или вводить 50, 99, 77 для использования подсказок");
            System.out.println("\nВведите ответ:");
            scanner.next();
        }
        int answer4= scanner.nextInt();
        answer4 = proverka(answer4, scanner);
        if (answer4 == 50) {
            useFifty(correct4, a4, b4, c4, d4);
            System.out.print("\nВведите ваш окончательный ответ: ");
            answer4 = scanner.nextInt();
        }
        if (answer4 == 99) {
            usedVoting(correct4, a4, b4, c4, d4);
            System.out.print("\nВведите ответ: ");
            answer4 = scanner.nextInt();
        }
        if (answer4 == 77) {
            useMistake(correct4, scanner);
            System.out.print("\nВведите ответ: ");
            answer4 = scanner.nextInt();
        }
        if (answer4 != correct4 && mistakeActive) {
            System.out.println("\nОтвет неверный, но у вас есть право на ошибку! Попробуйте снова:");
            mistakeActive = false;
            answer4 = scanner.nextInt();
        }
        if (answer4 == correct4) {
            money += 3000;
            safeMoney = money;
            System.out.println("\nНесгораемый вопрос.");
            System.out.println("\nОтвет правильный! Ваш выигрыш: " + money + " ₽");
        } else {
            System.out.println("\nОтвет неправильный! Вы проиграли. Ваш выигрыш: " + safeMoney + " ₽");
            return;
        }

        System.out.println("\nВопрос 6. Кто был первым президентом США?");
        String a5, b5, c5, d5;
        a5 = "Линкольн";
        b5 = "Вашингтон";
        c5 = "Джефферсон";
        d5 = "Трамп";
        System.out.println("\nВы можете использовать подсказки 50/50: введите 50," +
                " помощь зала: введите 99, Право на ошибку: введите 77");
        System.out.println("\n1) " + a5);
        System.out.println("2) " + b5);
        System.out.println("3) " + c5);
        System.out.println("4) " + d5);
        System.out.print("\nВаш ответ: ");
        int correct5 = 2;

        if (!scanner.hasNextInt()) {
            System.out.println("\nОшибка! Нужно вводить ответ 1 - 4 или вводить 50, 99, 77 для использования подсказок");
            System.out.println("\nВведите ответ:");
            scanner.next();
        }
        int answer5= scanner.nextInt();
        answer5 = proverka(answer5, scanner);
        if (answer5 == 50) {
            useFifty(correct5, a5, b5, c5, d5);
            System.out.print("\nВведите ваш окончательный ответ: ");
            answer5 = scanner.nextInt();
        }
        if (answer5 == 99) {
            usedVoting(correct5, a5, b5, c5, d5);
            System.out.print("\nВведите ответ: ");
            answer5 = scanner.nextInt();
        }
        if (answer5 == 77) {
            useMistake(correct5, scanner);
            System.out.print("\nВведите ответ: ");
            answer5 = scanner.nextInt();
        }
        if (answer5 != correct5 && mistakeActive) {
            System.out.println("\nОтвет неверный, но у вас есть право на ошибку! Попробуйте снова:");
            mistakeActive = false;
            answer5 = scanner.nextInt();
        }
        if (answer5 == correct5) {
            money += 5000;
            System.out.println("\nОтвет правильный! Ваш выигрыш: " + money + " ₽");
        } else {
            System.out.println("\nОтвет неправильный! Вы проиграли. Ваш выигрыш: " + safeMoney + " ₽");
            return;
        }

        System.out.println("\nВопрос 7. Какая самая длинная река в мире?");
        String a6, b6, c6, d6;
        a6 = "Нил";
        b6 = "Амазонка";
        c6 = "Янцзы";
        d6 = "Миссисипи";
        System.out.println("\nВы можете использовать подсказки 50/50: введите 50," +
                " помощь зала: введите 99, Право на ошибку: введите 77");
        System.out.println("\n1) " + a6);
        System.out.println("2) " + b6);
        System.out.println("3) " + c6);
        System.out.println("4) " + d6);
        System.out.print("\nВаш ответ: ");
        int correct6 = 1;

        if (!scanner.hasNextInt()) {
            System.out.println("\nОшибка! Нужно вводить ответ 1 - 4 или вводить 50, 99, 77 для использования подсказок");
            System.out.println("\nВведите ответ:");
            scanner.next();
        }
        int answer6 = scanner.nextInt();
        answer6 = proverka(answer6, scanner);
        if (answer6 == 50) {
            useFifty(correct6, a6, b6, c6, d6);
            System.out.print("\nВведите ваш окончательный ответ: ");
            answer6 = scanner.nextInt();
        }
        if (answer6 == 99) {
            usedVoting(correct6, a6, b6, c6, d6);
            System.out.print("\nВведите ответ: ");
            answer6 = scanner.nextInt();
        }
        if (answer6 == 77) {
            useMistake(correct6, scanner);
            System.out.print("\nВведите ответ: ");
            answer6 = scanner.nextInt();
        }
        if (answer6 != correct6 && mistakeActive) {
            System.out.println("\nОтвет неверный, но у вас есть право на ошибку! Попробуйте снова:");
            mistakeActive = false; // снимаем подсказку после первого использования
            answer6 = scanner.nextInt();
        }
        if (answer6 == correct6) {
            money += 10000;
            System.out.println("\nОтвет правильный! Ваш выигрыш: " + money + " ₽");
        } else {
            System.out.println("\nОтвет неправильный! Вы проиграли. Ваш выигрыш: " + safeMoney + " ₽");
            return;
        }

        System.out.println("\nВопрос 8. Какое космическое тело имеет наибольшую массу в нашей Солнечной системе?");
        String a7, b7, c7, d7;
        a7 = "Марс";
        b7 = "Земля";
        c7 = "Венера";
        d7 = "Юпитер";
        System.out.println("\nВы можете использовать подсказки 50/50: введите 50," +
                " помощь зала: введите 99, Право на ошибку: введите 77");
        System.out.println("\n1) " + a7);
        System.out.println("2) " + b7);
        System.out.println("3) " + c7);
        System.out.println("4) " + d7);
        System.out.print("\nВаш ответ: ");
        int correct7 = 4;

        if (!scanner.hasNextInt()) {
            System.out.println("\nОшибка! Нужно вводить ответ 1 - 4 или вводить 50, 99, 77 для использования подсказок");
            System.out.println("\nВведите ответ:");
            scanner.next();
        }
        int answer7 = scanner.nextInt();
        answer7 = proverka(answer7, scanner);
        if (answer7 == 50) {
            useFifty(correct7, a7, b7, c7, d7);
            System.out.print("\nВведите ваш окончательный ответ: ");
            answer7 = scanner.nextInt();
        }
        if (answer7 == 99) {
            usedVoting(correct7, a7, b7, c7, d7);
            System.out.print("\nВведите ответ: ");
            answer7 = scanner.nextInt();
        }
        if (answer7 == 77) {
            useMistake(correct7, scanner);
            System.out.print("\nВведите ответ: ");
            answer7 = scanner.nextInt();
        }
        if (answer7 != correct7 && mistakeActive) {
            System.out.println("\nОтвет неверный, но у вас есть право на ошибку! Попробуйте снова:");
            mistakeActive = false;
            answer7 = scanner.nextInt();
        }
        if (answer7 == correct7) {
            money += 10000;
            System.out.println("\nОтвет правильный! Ваш выигрыш: " + money + " ₽");
        } else {
            System.out.println("\nОтвет неправильный! Вы проиграли. Ваш выигрыш: " + safeMoney + " ₽");
            return;
        }

        System.out.println("\nВопрос 9. Когда началась и завершилась Вьетнамская война?");
        String a8, b8, c8, d8;
        a8 = "1226-1227";
        b8 = "1956-1966";
        c8 = "1922-1936";
        d8 = "1955-1975";
        System.out.println("\nВы можете использовать подсказки 50/50: введите 50," +
                " помощь зала: введите 99, Право на ошибку: введите 77");
        System.out.println("\n1) " + a8);
        System.out.println("2) " + b8);
        System.out.println("3) " + c8);
        System.out.println("4) " + d8);
        System.out.print("\nВаш ответ: ");
        int correct8 = 4;

        if (!scanner.hasNextInt()) {
            System.out.println("\nОшибка! Нужно вводить ответ 1 - 4 или вводить 50, 99, 77 для использования подсказок");
            System.out.println("\nВведите ответ:");
            scanner.next();
        }
        int answer8 = scanner.nextInt();
        answer8 = proverka(answer8, scanner);
        if (answer8 == 50) {
            useFifty(correct8, a8, b8, c8, d8);
            System.out.print("\nВведите ваш окончательный ответ: ");
            answer8 = scanner.nextInt();
        }
        if (answer8 == 99) {
            usedVoting(correct8, a8, b8, c8, d8);
            System.out.print("\nВведите ответ: ");
            answer8 = scanner.nextInt();
        }
        if (answer8 == 77) {
            useMistake(correct8, scanner);
            System.out.print("\nВведите ответ: ");
            answer8 = scanner.nextInt();
        }
        if (answer8 != correct8 && mistakeActive) {
            System.out.println("\nОтвет неверный, но у вас есть право на ошибку! Попробуйте снова:");
            mistakeActive = false;
            answer8 = scanner.nextInt();
        }
        if (answer8 == correct8) {
            money += 50000;
            System.out.println("\nОтвет правильный! Ваш выигрыш: " + money + " ₽");
        } else {
            System.out.println("\nОтвет неправильный! Вы проиграли. Ваш выигрыш: " + safeMoney + " ₽");
            return;
        }

        System.out.println("\nВопрос 10. Какая битва считается поворотной точкой Второй мировой войны на Восточном фронте?");
        String a9, b9, c9, d9;
        a9 = "Курская битва";
        b9 = "Сталинградская битва";
        c9 = "Битва за Москву";
        d9 = "Берлинская операция";
        System.out.println("\nВы можете использовать подсказки 50/50: введите 50," +
                " помощь зала: введите 99, Право на ошибку: введите 77");
        System.out.println("\n1) " + a9);
        System.out.println("2) " + b9);
        System.out.println("3) " + c9);
        System.out.println("4) " + d9);
        System.out.print("\nВаш ответ: ");
        int correct9 = 2;

        if (!scanner.hasNextInt()) {
            System.out.println("\nОшибка! Нужно вводить ответ 1 - 4 или вводить 50, 99, 77 для использования подсказок");
            System.out.println("\nВведите ответ:");
            scanner.next();
        }
        int answer9 = scanner.nextInt();
        answer9 = proverka(answer9, scanner);
        if (answer9 == 50) {
            useFifty(correct9, a9, b9, c9, d9);
            System.out.print("\nВведите ваш окончательный ответ: ");
            answer9 = scanner.nextInt();
        }
        if (answer9 == 99) {
            usedVoting(correct9, a9, b9, c9, d9);
            System.out.print("\nВведите ответ: ");
            answer9 = scanner.nextInt();
        }
        if (answer9 == 77) {
            useMistake(correct9, scanner);
            System.out.print("\nВведите ответ: ");
            answer9 = scanner.nextInt();
        }
        if (answer9 != correct9 && mistakeActive) {
            System.out.println("\nОтвет неверный, но у вас есть право на ошибку! Попробуйте снова:");
            mistakeActive = false;
            answer9 = scanner.nextInt();
        }
        if (answer9 == correct9) {
            money += 100000;
            safeMoney = money;
            System.out.println("\nНесгораемый уровень.");
            System.out.println("\nОтвет правильный! Ваш выигрыш: " + money + " ₽");
        } else {
            System.out.println("\nОтвет неправильный! Вы проиграли. Ваш выигрыш: " + safeMoney + " ₽");
            return;
        }

        System.out.println("\nВопрос 11. Название какого алкогольного напитка переводится с немецкого как «полынь»?");
        String a10, b10, c10, d10;
        a10 = "Вино";
        b10 = "Коньяк";
        c10 = "Водка";
        d10 = "Вермут";
        System.out.println("\nВы можете использовать подсказки 50/50: введите 50," +
                " помощь зала: введите 99, Право на ошибку: введите 77");
        System.out.println("\n1) " + a10);
        System.out.println("2) " + b10);
        System.out.println("3) " + c10);
        System.out.println("4) " + d10);
        System.out.println("\nВаш ответ: ");
        int correct10 = 4;

        if (!scanner.hasNextInt()) {
            System.out.println("\nОшибка! Нужно вводить ответ 1 - 4 или вводить 50, 99, 77 для использования подсказок");
            System.out.println("\nВведите ответ:");
            scanner.next();
        }
        int answer10 = scanner.nextInt();
        answer10 = proverka(answer10, scanner);
        if (answer10 == 50) {
            useFifty(correct10, a10, b10, c10, d10);
            System.out.print("\nВведите ваш окончательный ответ: ");
            answer10 = scanner.nextInt();
        }
        if (answer10 == 99) {
            usedVoting(correct10, a10, b10, c10, d10);
            System.out.print("\nВведите ответ: ");
            answer10 = scanner.nextInt();
        }
        if (answer10 == 77) {
            useMistake(correct10, scanner);
            System.out.print("\nВведите ответ: ");
            answer10 = scanner.nextInt();
        }
        if (answer10 != correct10 && mistakeActive) {
            System.out.println("\nОтвет неверный, но у вас есть право на ошибку! Попробуйте снова:");
            mistakeActive = false;
            answer10 = scanner.nextInt();
        }
        if (answer10 == correct10) {
            money += 150000;
            System.out.println("\nОтвет правильный! Ваш выигрыш: " + money + " ₽");
        } else {
            System.out.println("\nОтвет неправильный! Вы проиграли. Ваш выигрыш: " + safeMoney + " ₽");
            return;
        }

        System.out.println("\nВопрос 12. На что кладут руку члены английского общества лысых во время присяги?");
        String a11, b11, c11, d11;
        a11 = "Шар для боулинга";
        b11 = "Футбольный мяч";
        c11 = "Бильярдный шар";
        d11 = "Кокосовый орех";
        System.out.println("\nВы можете использовать подсказки 50/50: введите 50," +
                " помощь зала: введите 99, Право на ошибку: введите 77");
        System.out.println("\n1) " + a11);
        System.out.println("2) " + b11);
        System.out.println("3) " + c11);
        System.out.println("4) " + d11);
        System.out.println("\nВаш ответ: ");
        int correct11 = 3;

        if (!scanner.hasNextInt()) {
            System.out.println("\nОшибка! Нужно вводить ответ 1 - 4 или вводить 50, 99, 77 для использования подсказок");
            System.out.println("\nВведите ответ:");
            scanner.next();
        }
        int answer11 = scanner.nextInt();
        answer11 = proverka(answer11, scanner);
        if (answer11 == 50) {
            useFifty(correct11, a11, b11, c11, d11);
            System.out.print("\nВведите ваш окончательный ответ: ");
            answer11 = scanner.nextInt();
        }
        if (answer11 == 99) {
            usedVoting(correct11, a11, b11, c11, d11);
            System.out.print("\nВведите ответ: ");
            answer11 = scanner.nextInt();
        }
        if (answer11 == 77) {
            useMistake(correct11, scanner);
            System.out.print("\nВведите ответ: ");
            answer11 = scanner.nextInt();
        }
        if (answer11 != correct11 && mistakeActive) {
            System.out.println("\nОтвет неверный, но у вас есть право на ошибку! Попробуйте снова:");
            mistakeActive = false;
            answer11 = scanner.nextInt();
        }
        if (answer11 == correct11) {
            money += 200000;
            System.out.println("\nОтвет правильный! Ваш выигрыш: " + money + " ₽");
        } else {
            System.out.println("\nОтвет неправильный! Вы проиграли. Ваш выигрыш: " + safeMoney + " ₽");
            return;
        }

        System.out.println("\nВопрос 13. Сколько костей в теле человека?");
        String a12, b12, c12, d12;
        a12 = "265";
        b12 = "399";
        c12 = "206";
        d12 = "159";
        System.out.println("\nВы можете использовать подсказки 50/50: введите 50," +
                " помощь зала: введите 99, Право на ошибку: введите 77");
        System.out.println("\n1) " + a12);
        System.out.println("2) " + b12);
        System.out.println("3) " + c12);
        System.out.println("4) " + d12);
        System.out.println("\nВаш ответ: ");
        int correct12 = 3;

        if (!scanner.hasNextInt()) {
            System.out.println("\nОшибка! Нужно вводить ответ 1 - 4 или вводить 50, 99, 77 для использования подсказок");
            System.out.println("\nВведите ответ:");
            scanner.next();
        }
        int answer12 = scanner.nextInt();
        answer12 = proverka(answer12, scanner);
        if (answer12 == 50) {
            useFifty(correct12, a12, b12, c12, d12);
            System.out.print("\nВведите ваш окончательный ответ: ");
            answer12 = scanner.nextInt();
        }
        if (answer12 == 99) {
            usedVoting(correct12, a12, b12, c12, d12);
            System.out.print("\nВведите ответ: ");
            answer12 = scanner.nextInt();
        }
        if (answer12 == 77) {
            useMistake(correct11, scanner);
            System.out.print("\nВведите ответ: ");
            answer12 = scanner.nextInt();
        }
        if (answer12 != correct12 && mistakeActive) {
            System.out.println("\nОтвет неверный, но у вас есть право на ошибку! Попробуйте снова:");
            mistakeActive = false;
            answer12 = scanner.nextInt();
        }
        if (answer12 == correct12) {
            money += 300000;
            System.out.println("\nОтвет правильный! Ваш выигрыш: " + money + " ₽");
        } else {
            System.out.println("\nОтвет неправильный! Вы проиграли. Ваш выигрыш: " + safeMoney + " ₽");
            return;
        }

        System.out.println("\nВопрос 14. В каком году колумб приплыл в америку?");
        String a13, b13, c13, d13;
        a13 = "1667";
        b13 = "1778";
        c13 = "1492";
        d13 = "1843";
        System.out.println("\nВы можете использовать подсказки 50/50: введите 50," +
                " помощь зала: введите 99, Право на ошибку: введите 77");
        System.out.println("\n1) " + a13);
        System.out.println("2) " + b13);
        System.out.println("3) " + c13);
        System.out.println("4) " + d13);
        System.out.println("\nВаш ответ: ");
        int correct13 = 3;

        if (!scanner.hasNextInt()) {
            System.out.println("\nОшибка! Нужно вводить ответ 1 - 4 или вводить 50, 99, 77 для использования подсказок");
            System.out.println("\nВведите ответ:");
            scanner.next();
        }
        int answer13 = scanner.nextInt();
        answer13 = proverka(answer13, scanner);
        if (answer13 == 50) {
            useFifty(correct13, a13, b13, c13, d13);
            System.out.print("\nВведите ваш окончательный ответ: ");
            answer13 = scanner.nextInt();
        }
        if (answer13 == 99) {
            usedVoting(correct13, a13, b13, c13, d13);
            System.out.print("\nВведите ответ: ");
            answer13 = scanner.nextInt();
        }
        if (answer13 == 77) {
            useMistake(correct11, scanner);
            System.out.print("\nВведите ответ: ");
            answer13 = scanner.nextInt();
        }
        if (answer13 != correct13 && mistakeActive) {
            System.out.println("\nОтвет неверный, но у вас есть право на ошибку! Попробуйте снова:");
            mistakeActive = false;
            answer13 = scanner.nextInt();
        }
        if (answer13 == correct13) {
            money += 500000;
            System.out.println("\nОтвет правильный! Ваш выигрыш: " + money + " ₽");
        } else {
            System.out.println("\nОтвет неправильный! Вы проиграли. Ваш выигрыш: " + safeMoney + " ₽");
            return;
        }

        System.out.println("\nВопрос 15. Какого ордена не было у первого советского космонавта Юрия Гагарина?");
        String a14, b14, c14, d14;
        a14 = "Ожерелье Нила";
        b14 = "Крест Грюнвальда";
        c14 = "Плайя Хон";
        d14 = "Орден двойного дракона";
        System.out.println("\nВы можете использовать подсказки 50/50: введите 50," +
                " помощь зала: введите 99, Право на ошибку: введите 77");
        System.out.println("\n1) " + a14);
        System.out.println("2) " + b14);
        System.out.println("3) " + c14);
        System.out.println("4) " + d14);
        System.out.println("\nВаш ответ: ");
        int correct14 = 4;

        if (!scanner.hasNextInt()) {
            System.out.println("\nОшибка! Нужно вводить ответ 1 - 4 или вводить 50, 99, 77 для использования подсказок");
            System.out.println("\nВведите ответ:");
            scanner.next();
        }
        int answer14 = scanner.nextInt();
        answer14 = proverka(answer14, scanner);
        if (answer14 == 50) {
            useFifty(correct14, a14, b14, c14, d14);
            System.out.print("\nВведите ваш окончательный ответ: ");
            answer14 = scanner.nextInt();
        }
        if (answer14 == 99) {
            usedVoting(correct14, a14, b14, c14, d14);
            System.out.print("\nВведите ответ: ");
            answer14 = scanner.nextInt();
        }
        if (answer14 == 77) {
            useMistake(correct11, scanner);
            System.out.print("\nВведите ответ: ");
            answer14 = scanner.nextInt();
        }
        if (answer14 != correct14 && mistakeActive) {
            System.out.println("\nОтвет неверный, но у вас есть право на ошибку! Попробуйте снова:");
            mistakeActive = false; // снимаем подсказку после первого использования
            answer14 = scanner.nextInt();
        }
        if (answer14 == correct14) {
            money += 1000000;
            safeMoney = money;
            System.out.println("\nОтвет правильный! Ваш выигрыш: " + money + " ₽");
            System.out.println("\nУРА ТЫ ПОБЕДИЛ!!!!!");
        } else {
            System.out.println("\nОтвет неправильный! Вы проиграли. Ваш выигрыш: " + safeMoney + " ₽");
        }
    }

    public static void useFifty(int correct, String a, String b, String c, String d) {
        if (usedFifty) {
            System.out.println("\nВы уже использовали подсказку 50/50!");
            return;
        }
        usedFifty = true;
        System.out.println("\nПодсказка 50/50 активирована!");

        if (correct == 1) {
            System.out.println("\n1) " + a);
            System.out.println("3) " + c);
        } else if (correct == 2) {
            System.out.println("\n2) " + b);
            System.out.println("4) " + d);
        } else if (correct == 3) {
            System.out.println("\n3) " + c);
            System.out.println("1) " + a);
        } else if (correct == 4) {
            System.out.println("4) " + d);
            System.out.println("2) " + b);
        }
    }

    public static void usedVoting(int correct, String a, String b, String c, String d) {
        if (usedVoting) {
            System.out.println("\nВы уже использовали подсказку Помощь зала!");
            return;
        }
        usedVoting = true;
        System.out.println("\nПодсказка Помощь зала активирована!");

        if (correct == 1) {
            System.out.println(a + " 70%");
            System.out.println(b + " 10%");
            System.out.println(c + " 5%");
            System.out.println(d + " 15%");
        } else if (correct == 2) {
            System.out.println(a + " 5%");
            System.out.println(b + " 70%");
            System.out.println(c + " 10%");
            System.out.println(d + " 15%");
        } else if (correct == 3) {
            System.out.println(a + " 5%");
            System.out.println(b + " 10%");
            System.out.println(c + " 70%");
            System.out.println(d + " 15%");
        } else if (correct == 4) {
            System.out.println(a + " 5%");
            System.out.println(b + " 10%");
            System.out.println(c + " 15%");
            System.out.println(d + " 70%");
        }
    }

    public static void useMistake(int correct, Scanner scanner) {
        if (usedMistake) {
            System.out.println("\nВы уже использовали подсказку 'Право на ошибку'!");
            return;
        }

        usedMistake = true;
        mistakeActive = true;

        System.out.println("\nПодсказка 'Право на ошибку' активирована!");
        System.out.println("Если вы ошибётесь — сможете попробовать ещё раз!");

        if (!usedMistake) {
            System.out.println("Неверно! Но у тебя есть право на ошибку. Попробуй ещё раз.");
            usedMistake = true;
            int answer = scanner.nextInt();
        }
    }

    public static int proverka(int answer, Scanner scanner) {

        if (answer != 1 && answer != 2 && answer != 3 && answer != 4 &&
                answer != 50 && answer != 77 && answer != 99) {
            System.out.println("Ответ введён некорректно! Введите число от 1 до 4 или 50 / 77 / 99 для подсказок:");
            System.out.print("Ваш ответ: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Ошибка! Введите только 1 - 4.");
                scanner.next();
            }
            answer = scanner.nextInt();
        }
        return answer;
    }
}


