import java.util.Scanner;

public class Reggie {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        SafeInput.getRegExString(input, "Enter a sample SSN (format only)", "^\\d{3}-\\d{2}-\\d{4}$");
        System.out.println("SSN format accepted.");
        SafeInput.getRegExString(input, "Enter a sample UC M number", "^(M|m)\\d{5}$");
        System.out.println("M-number format accepted.");
        String choice = SafeInput.getRegExString(input, "Open, Save, View, or Quit [O/S/V/Q]", "^[OoSsVvQq]$");
        System.out.println("Menu choice accepted: " + choice.toUpperCase());
    }
}
