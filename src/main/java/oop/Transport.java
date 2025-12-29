package oop;

public class Transport {
    public String model;
    public int speed;

    public Transport(String model, int speed) {
        this.model = model;
        this.speed = speed;
    }

    public void info() {
        System.out.println("\n Модель транспорта " + model + " максимальная скорость " + speed + " км/ч");
    }

    public String getBrand() {
        return model;
    }

    public void setBrand(String brand) {
        this.model = brand;
    }

    public int getSpeed() {
        return speed;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }
}
