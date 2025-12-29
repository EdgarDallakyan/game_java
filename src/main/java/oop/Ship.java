package oop;

public class Ship extends Transport {
    private String shipType;

    public Ship(String model, int speed, String shipType) {
        super(model, speed);
        this.shipType = shipType;
    }

    @Override
    public void info() {
        System.out.println("\nКорабль — модель (название): " + model + ", скорость: " + speed +
                " узлов, тип: " + shipType);
    }
}
