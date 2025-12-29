package oop;

public class Airplane extends Transport {

    private int flightRange;

    private String airplaneType;

    public Airplane(String model, int speed, int flightRange, String airplaneType) {
        super(model, speed);
        this.flightRange = flightRange;
        this.airplaneType = airplaneType;
    }
        @Override
    public void info() {
        System.out.println("\nСамолет — модель (название): " + model + ", скорость: " + speed +
                " км/ч, дальность полета: " + flightRange + " км," + " тип: " + airplaneType);
    }
}
