package oop;

public class Main {
    public static void main(String[] args) {
        Transport train = new Train("Сапсан", 320, 25);
        Transport ship = new Ship("Аврора", 19, "Крейсер");
        Transport airplane = new Airplane("Боинг - 747", 988, 2850, "Пассажирский");

        train.info();
        ship.info();
        airplane.info();
    }
}
