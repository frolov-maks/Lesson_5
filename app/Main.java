package app;
import java.sql.SQLOutput;
import java.util.Scanner;

public class Main {
    static private final double a = 2.5;
    static private final double b = 4.3;
    static private final double c = 6.7;
    static double value;
    static double result;
    static double income;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Please, enter your value:");
        if (scanner.hasNextDouble()) {
            double value = scanner.nextDouble();
            if (0 < value && value <= 10000) {
                System.out.println("Your value is " + value);
                result = (value * a) / 100;
                System.out.println("Your tax = " + result);
                income = value - result;
                System.out.println("Payments after taxes = " + income);
            } else if (10000 < value && value <= 25000) {
                System.out.println("Your value is " + value);
                result = (value * b) / 100;
                System.out.println("Your tax = " + result);
                income = value - result;
                System.out.println("Payments after taxes = " + income);
            } else if (value > 25000) {
                System.out.println("Your value is " + value);
                result = (value * c) / 100;
                System.out.println("Your tax = " + result);
                income = value - result;
                System.out.println("Payments after taxes = " + income);
            } else {
                System.out.println("Your entry cannot be less than 0");
            }
        } else  {
            System.out.println("Your entry is incorrect!\n" +
                    "1) Please use only numeric symbols.\n" +
                    "2) Your entry cannot be less than 0");
        }
    }
}