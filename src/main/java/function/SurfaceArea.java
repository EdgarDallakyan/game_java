package function;

public class SurfaceArea {

    public static double cubeArea(double a) {
        double squareCube = 6 * Math.pow(a, 2);
        return squareCube;
    }

    public static double parallelepipedArea(double a, double b, double h) {
        double squareParallelepiped = 2 * ((a * b) + (a * h) + (b * h));
        return squareParallelepiped;
    }

    public static double cylinderSurface(double r, double h) {
        return 2 * Math.PI * r * (r + h);
    }

    public static double coneSurface(double r, double l) {
        return Math.PI * r * (l + r);
    }

    public static double sphereSurface(double r) {
        return 4 * Math.PI * Math.pow(r, 2);
    }

    public static double regularPyramidSurface(double a, int n, double l) {
        double baseArea = 0.25 * n * a * a / Math.tan(Math.PI / n);
        double lateralArea = 0.5 * n * a * l;
        return baseArea + lateralArea;
    }

    public static void main(String[] args) {
        double rsl = cylinderSurface(3, 8);
        double rsl1 = coneSurface(7, 6);
        double rsl2 = sphereSurface(5);
        double rsl3 = regularPyramidSurface(3, 7,  8);
        double rsl4 = cubeArea(2);
        System.out.println("\nПлощадь поверхности цилиндра: " + rsl);
        System.out.println("Площадь поверхности конуса: " + rsl1);
        System.out.println("Площадь поверхности шара: " + rsl2);
        System.out.println("Площадь поверхности пирамиды: " + rsl3);
        System.out.println("Площадь поверхности куба с ребром " + rsl4);
    }
}