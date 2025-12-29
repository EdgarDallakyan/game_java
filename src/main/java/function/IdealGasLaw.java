package function;

public class IdealGasLaw {

    public static double pressure(double n, double T, double V) {
        return (n * 8.31 * T) / V;
    }

    public static double volume(double n, double T, double p) {
        return (n * 8.31 * T) / p;
    }

    public static double temperature(double p, double V, double n) {
        return (p * V) / (n * 8.31);
    }

    public static void main(String[] args) {
        double rsl = pressure(2, 300, 0.05);
        double rsl1 = volume(2, 300, 6);
        double rsl2 = temperature(2, 300, 6);
        System.out.println("\nОбъем: " + rsl1 + " м³");
        System.out.println("\nДавление: " + rsl + " Па");
        System.out.println("\nТемпература: " + rsl2 + " градусов цельсия");
    }
}
