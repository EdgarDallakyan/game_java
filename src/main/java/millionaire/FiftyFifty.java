package millionaire;

import java.util.Random;

public class FiftyFifty implements Help {

    @Override
    public void use(Question q, Player p) {
        if (p.isUsedFiftyFifty()) {
            System.out.println("\nПодсказка 50/50 уже была использована!");
            return; // выходим из метода, чтобы не использовать подсказку повторно
        }

        p.setUsedFiftyFifty(true);
        System.out.println("\nПодсказка 50/50 активирована!");

        int correct = q.getCorrect(); // сохраняем номер правильного ответа

        int wrong; // переменная хранит рандом неправильный ответ

        Random rand = new Random();

        while (true) { // бесконечный цикл, ищет неправильный ответ
            wrong = rand.nextInt(4) + 1; //Тут создается случайное число от 0 до 3. Мы прибавляем 1, чтобы число соответствовало номерам вариантов ответа (1-4).
            if (wrong != correct) {
                break; // если правильный и неправильный совпадает — выходим из цикла
            }
        }

        System.out.println("\nОставшиеся варианты:");
        System.out.println(correct + ") " + q.getAnswers()[correct - 1]);
        System.out.println(wrong + ") " + q.getAnswers()[wrong - 1]);
    }
}



