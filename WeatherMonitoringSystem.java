import java.util.Scanner;
public class WeatherMonitoringSystem {
    public static double convertToFahrenheit(double celsius) {
        return (double) ((celsius * 9.0 / 5.0) + 32);
    }
    public static double calculateAverage(double[] arr) {
        double sum = 0;
        for (double temp : arr) {
            sum += temp;
        }
        return sum / arr.length;
    }
    public static int getHighest(double[] arr) {
        int index = 0;
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > arr[index]) {
                index = i;
            }
        }
        return index;
    }
    public static int getLowest(double[] arr) {
        int index = 0;
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < arr[index]) {
                index = i;
            }
        }
        return index;
    }
    public static String checkTrend(double[] arr) {
        double first = arr[0];
        double last = arr[arr.length - 1];

        if (last > first) {
            return "Rising";
        } else if (last < first) {
            return "Falling";
        } else {
            return "No Change";
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] celsius = new double[7];
        double[] fahrenheit = new double[7];
        System.out.println("Enter temperature for 7 days (Celsius):");
        for (int i = 0; i < 7; i++) {
            System.out.print("Day " + (i + 1) + ": ");
            celsius[i] = sc.nextDouble();
            fahrenheit[i] = convertToFahrenheit(celsius[i]);
        }
        double average = calculateAverage(celsius);
        int highestIndex = getHighest(celsius);
        int lowestIndex = getLowest(celsius);
        String trend = checkTrend(celsius);
        System.out.println("\n--- Temperature Report ---");
        for (int i = 0; i < 7; i++) {
            System.out.println("Day " + (i + 1) + ": " + fahrenheit[i] + " °F");
        }
        System.out.println("\nAverage Temperature: " + average + " °C");
        System.out.println("Highest Temperature: " + celsius[highestIndex] + " °C (Day " + (highestIndex + 1) + ")");
        System.out.println("Lowest Temperature: " + celsius[lowestIndex] + " °C (Day " + (lowestIndex + 1) + ")");
        System.out.println("Temperature Trend: " + trend);
    }
}