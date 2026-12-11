import java.util.Scanner;

public class CheckOut {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double total = 0;
        do {
            total += SafeInput.getRangedDouble(input, "Enter the item price", 0.50, 10.00);
        } while (SafeInput.getYNConfirm(input, "Do you have another item?"));
        System.out.printf("Total cost: $%.2f%n", total);
    }
}
