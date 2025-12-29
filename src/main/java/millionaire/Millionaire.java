package millionaire;

import java.util.Scanner;

public class Millionaire {
    private Player player;
    private Admin admin;
    private Scanner scanner;
    private FiftyFifty fifty;
    private AudienceHelp audience;
    private MistakeHelp mistake;


    public Millionaire() {

        player = new Player(0, 0, false, false, false, false);
        admin = new Admin();
        scanner = new Scanner(System.in);
        fifty = new FiftyFifty();
        audience = new AudienceHelp();
        mistake = new MistakeHelp();
    }

    public void start() {
        System.out.println("\nДобро пожаловать в игру: Кто хочет стать миллионером!");
        System.out.println("----------------------------------------------------");
        System.out.println("Правила: 1–4 — ответ, 50 — 50/50, 77 — помощь зала, 99 — право на ошибку.");
        System.out.println();
        // выводим приветствие и правила

        int questionIndex = 0; // счетчик текущего вопроса

        for (Question q : Question.questions) { // цикл — перебирается все вопросы по очереди

            questionIndex++; // увеличиваем номер вопроса

            admin.showQuestion(q);
            // показываем текст вопроса и варианты ответов

            System.out.print("\nВведите ответ: ");
            int answer; // переменная для ответа пользователя

            while (true) { // бесконечный цикл, чтобы пользователь ввёл корректное значение

                if (!scanner.hasNextInt()) {
                    System.out.print("Ошибка! Введите число 1–4 — для ответа, 50 — 50/50, 77 — помощь зала, 99 — право на ошибку: ");
                    scanner.next(); // очищаем неправильный ввод
                    continue; // просим ввести снова
                }

                answer = scanner.nextInt(); // считываем число

                if (answer == 1 || answer == 2 || answer == 3 || answer == 4 ||
                        answer == 50 || answer == 77 || answer == 99) {
                    break;
                }

                System.out.print("Некорректно! Введите 1–4 или 50 / 77 / 99: "); // если число не подходит — просим снова
            }

            if (answer == 50) {
                fifty.use(q, player); // тут я вызываю подсказку 50/50

                System.out.print("Введите ваш ответ: ");
                while (true) {
                    if (!scanner.hasNextInt()) {
                        System.out.print("Ошибка! Введите число: ");
                        scanner.next();
                        continue;
                    }
                    answer = scanner.nextInt();
                    if (answer >= 1 && answer <= 4)
                        break;
                    System.out.print("Введите число от 1 до 4: ");
                }
            }

            if (answer == 77) {
                audience.use(q, player);
                System.out.print("Введите ваш ответ: ");
                while (true) {
                    if (!scanner.hasNextInt()) {
                        System.out.print("Ошибка! Введите число: ");
                        scanner.next();
                        continue;
                    }
                    answer = scanner.nextInt();
                    if (answer >= 1 && answer <= 4)
                        break;
                    System.out.print("Введите число от 1 до 4: ");
                }
            }

            if (answer == 99) {
                mistake.use(q, player);
                System.out.print("Введите ваш ответ: ");
                while (true) {
                    if (!scanner.hasNextInt()) {
                        System.out.print("Ошибка! Введите число: ");
                        scanner.next();
                        continue;
                    }
                    answer = scanner.nextInt();
                    if (answer >= 1 && answer <= 4)
                        break;
                    System.out.print("Введите число от 1 до 4: ");
                }
            }

            // ПРОВЕРКА ОТВЕТА
            if (answer == q.getCorrect()) {
                System.out.println("\nОтвет правильный!");
                player.addMoney(1000);

                if (questionIndex == 5 || questionIndex == 10 || questionIndex == 15) {
                    player.setSafeMoney(player.getMoney()); // тут мы сохраняем несгораемую сумму

                    System.out.println("Несгораемая сумма: " + player.getSafeMoney() + " ₽");
                }

                System.out.println("Текущий выигрыш: " + player.getMoney() + " ₽");
                System.out.println("---------------------------------");

            } else { // если ответ неправильный
                if (player.isMistakeActive()) { // если активно право на ошибку
                    System.out.println("\nОтвет неверный! Попробуйте ещё раз.");
                    player.setMistakeActive(false); // отключаем право на ошибку

                    System.out.print("Введите новый ответ: ");
                    while (true) {
                        if (!scanner.hasNextInt()) {
                            System.out.print("Ошибка! Введите число: ");
                            scanner.next();
                            continue;
                        }
                        answer = scanner.nextInt();
                        if (answer >= 1 && answer <= 4) break;
                        System.out.print("Введите число от 1 до 4: ");
                    }

                    if (answer == q.getCorrect()) { // если второй ответ правильный
                        System.out.println("\nТеперь правильно!");
                        player.addMoney(1000);
                        System.out.println("Текущий выигрыш: " + player.getMoney() + " ₽");
                        System.out.println("---------------------------------");
                        continue; // переходим к следующему вопросу
                    }
                }

                System.out.println("\nОтвет неверный! Игра окончена.");

                if (questionIndex < 5) {
                    player.setMoney(0);// если не дошли до 5 вопроса — выигрыш 0
                } else {
                    player.setMoney(player.getSafeMoney()); // иначе — забирает несгораемую сумму
                }
                break; // завершаем игру
            }
        }

        System.out.println("\nИгра завершена. Ваш итоговый выигрыш: " + player.getMoney() + " ₽");
    }

    public static void main(String[] args) {
        new Millionaire().start();
    }
}




