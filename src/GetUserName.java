import java.util.Scanner;

public class GetUserName {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String first = SafeInput.getNonZeroLenString(input, "Enter your first name");
        String last = SafeInput.getNonZeroLenString(input, "Enter your last name");
        System.out.println("Your full name is: " + first + " " + last);
    }
}
