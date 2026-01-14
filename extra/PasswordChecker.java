package extra;
import java.util.Scanner;

public class PasswordChecker {
    static private final String BLUE = "\u001B[34m";
    static private final String RESET = "\u001B[0m";
    public static final String RED = "\u001B[31m";

    public static void main(String[] args) {
        boolean hasUpperCase = false;
        boolean hasNumber = false;
        boolean hasSpecSymb = false;
        Scanner scanner = new Scanner(System.in);
        System.out.println(RED + "To create a strong password follow instruction!\n" + RESET +
                "Length: 8-16 symbols\n" +
                "Your password must include:\n" +
                "• 1 upper case letter\n" +
                "• 1 Digit 0-9\n" +
                "• 1 special symbol from the list: !, @, #, $, %\n" +
                "• Password should not start with number\n" +
                BLUE + "Please, enter your password:\n" + RESET);
        String pass = scanner.nextLine();
        if (pass.length() < 8 || pass.length() > 16) {
            System.out.println("WEAK password. Please, create a password according to instructions.");
            return;
        }
        else if (Character.isDigit(pass.charAt(0))) {
            System.out.println("WEAK password. Please, create a password according to instructions.");
            return;
        }
        for (int i = 0; i < pass.length(); i++) {

            char c = pass.charAt(i);

            if (Character.isDigit(c)) {
                hasNumber = true;
            } else if (Character.isUpperCase(c)) {
                hasUpperCase = true;
            } else if (c == '!' || c == '@' || c == '#' || c == '$' || c == '%') {
                hasSpecSymb = true;
            }
        }
        if (hasUpperCase  && hasNumber  && hasSpecSymb) {
            System.out.println("STRONG password.");
        } else {
            System.out.println("WEAK password. Please, create a password according to instructions.");
        }
    }
}