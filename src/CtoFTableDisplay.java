public class CtoFTableDisplay {
    public static void main(String[] args) {
        System.out.printf("%8s %11s%n", "Celsius", "Fahrenheit");
        for (int temperature = -100; temperature <= 100; temperature++) {
            System.out.printf("%8d %11.1f%n", temperature, CtoF(temperature));
        }
    }

    public static double CtoF(double celsius) {
        return celsius * 9 / 5 + 32;
    }
}
