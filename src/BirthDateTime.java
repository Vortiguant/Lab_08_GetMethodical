import java.util.Scanner;

public class BirthDateTime {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int year = SafeInput.getRangedInt(input, "Birth year", 1950, 2015);
        int month = SafeInput.getRangedInt(input, "Birth month", 1, 12);
        int maxDay;
        switch (month) {
            case 2:
                boolean leap = year % 4 == 0 && (year % 100 != 0 || year % 400 == 0);
                maxDay = leap ? 29 : 28;
                break;
            case 4:
            case 6:
            case 9:
            case 11:
                maxDay = 30;
                break;
            default:
                maxDay = 31;
        }
        int day = SafeInput.getRangedInt(input, "Birth day", 1, maxDay);
        int hour = SafeInput.getRangedInt(input, "Birth hour", 1, 24);
        int minute = SafeInput.getRangedInt(input, "Birth minute", 1, 59);
        System.out.printf("Birth date and time: %04d-%02d-%02d %02d:%02d%n", year, month, day, hour, minute);
    }
}
