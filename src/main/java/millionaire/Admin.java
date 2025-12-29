package millionaire;

public class Admin {

    public void showQuestion(Question q) { // метод нужен для показа одного вопроса, принимает объект Question
        System.out.println();
        System.out.println(q.getText());
        String[] a = q.getAnswers(); // получаем массив вариантов ответов из объекта Question
        System.out.println();
        System.out.println("1) " + a[0]);
        System.out.println("2) " + a[1]);
        System.out.println("3) " + a[2]);
        System.out.println("4) " + a[3]);
        System.out.println("Подсказки: введите 50 для 50/50, 77 для помощи зала, 99 для права на ошибку.");

    }

    public void showResult(boolean correct) { // метод для отображения результата ответа игрока
        if (correct){
            System.out.println("Ответ правильный!");
        } else {
            System.out.println("Ответ неправильный!");
        }
    }
}
