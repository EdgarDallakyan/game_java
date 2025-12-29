package millionaire;

public class MistakeHelp implements Help {

    @Override
    public void use(Question q, Player p) {

        if (p.isUsedMistake()) {
            System.out.println("\nПодсказка 'Право на ошибку' уже использована!");
            return; // выходим из метода, чтобы подсказка не сработала повторно
        }

        p.setUsedMistake(true); // ставим флаг, что подсказка использована
        p.setMistakeActive(true); // активируем право на повторную попытку при неверном ответе

        System.out.println("\nПодсказка 'Право на ошибку' активирована!");
        System.out.println("Если ответите неверно — сможете попробовать ещё раз.");
    }
}
