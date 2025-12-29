package recursion;

import java.util.Scanner;

public class Prof {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("\nВведите двоичное число: ");
        String binary = scanner.next();
        int decimal = binaryToDecimal(binary, 0);
        System.out.println("\nДесятичное число: " + decimal);
    }




    public static int binaryToDecimal(String binary, int index) {
        if (index == binary.length()) {
            return binary.length();
        }
        int bit = binary.charAt(index) - '0';
        return bit * (int) Math.pow(2, binary.length() - 1 - index) + binaryToDecimal(binary, index + 1);
    }
}
