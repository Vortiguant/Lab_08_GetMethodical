import java.util.Scanner;

public class DevTest {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Text: " + SafeInput.getNonZeroLenString(input, "Enter text"));
        System.out.println("Integer: " + SafeInput.getInt(input, "Enter an integer"));
        System.out.println("Double: " + SafeInput.getDouble(input, "Enter a double"));
        System.out.println("Ranged integer: " + SafeInput.getRangedInt(input, "Enter an integer", 1, 5));
        System.out.println("Ranged double: " + SafeInput.getRangedDouble(input, "Enter a double", 0.5, 2.5));
        System.out.println("Confirmation: " + SafeInput.getYNConfirm(input, "Continue?"));
        System.out.println("Matched: " + SafeInput.getRegExString(input, "Enter three digits", "\\d{3}"));
    }
}
