package oop;

public class Train extends Transport {
    private int numberOfWagons;

    public Train(String model, int speed, int numberOfWagons) {
        super(model, speed);
        this.numberOfWagons = numberOfWagons;
    }

    @Override
    public void info() {
        System.out.println("\nПоезд — модель (название): " + model + ", скорость: " + speed +
                " км/ч, количество вагонов: " + numberOfWagons);
    }
}


// персонаж абстрак класс
// поля хр, поле удары правой и левой рукой, поле удары правой и левой ногой, поле супер удар, поле мана,
//реализация блока
//при ударе хр
//при супер ударе половина хр