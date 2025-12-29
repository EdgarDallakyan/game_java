package millionaire;

import java.util.Random;

public class AudienceHelp implements Help {

    @Override
    public void use(Question q, Player p) {

        if (p.isUsedAudience()) {
            System.out.println("Помощь зала уже использована!");
            return;
        }

        p.setUsedAudience(true);
        System.out.println("Мнение зала:");

        Random rand = new Random();
        int correct = q.getCorrect();

        for (int i = 1; i <= 4; i++) { // цикл по всем четырём вариантам ответа
            if (i == correct) {
                System.out.println(i + ") " + (60 + rand.nextInt(21)) + "%"); // правильному ответу даём больше голосов (случайно от 60 до 80%)
            } else {
                System.out.println(i + ") " + rand.nextInt(20) + "%"); // каждому неправильному даём случайные проценты от 0 до 19%
            }
        }
    }
}
