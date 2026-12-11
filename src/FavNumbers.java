import java.util.Scanner;

public class FavNumbers {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int favoriteInt = SafeInput.getInt(input, "Enter your favorite integer");
        double favoriteDouble = SafeInput.getDouble(input, "Enter your favorite double");
        System.out.println("Favorite integer: " + favoriteInt);
        System.out.println("Favorite double: " + favoriteDouble);
    }
}
