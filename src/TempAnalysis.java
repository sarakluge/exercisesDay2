import java.util.Scanner;

public class TempAnalysis {
    public static void analyzeTemp(){
        Scanner scanner = new Scanner(System.in);

        double[] weeklyTemp = new double[7];
        String[] weekDays = {"Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"};

        double averageTemp = 0.0;
        double totalTemp = 0.0;
        int hottestDayIndex = 0;
        int coldestDayIndex = 0;
        int daysOver20 = 0;

        for (int i = 0; i < 7; i++){
            System.out.println("Write the temp for " + weekDays[i] + ": ");
            double temp = scanner.nextDouble();
            weeklyTemp[i] = temp;
            totalTemp += temp;
        }

        double highestTemp = weeklyTemp[0];
        double lowestTemp = weeklyTemp[0];

        averageTemp = totalTemp / 7;
        System.out.printf("The average temperature for the week is: %.2f%n", averageTemp);

        for (int i = 0; i < weeklyTemp.length; i++) {
            if (weeklyTemp[i] > highestTemp) {
                highestTemp = weeklyTemp[i];
                hottestDayIndex = i;
            }
        }
        System.out.printf("Hottest day was %s, the temperature was: %.2f%n", weekDays[hottestDayIndex], highestTemp);

        for (int i = 0; i < weeklyTemp.length; i++) {
            if (weeklyTemp[i] < lowestTemp) {
                lowestTemp = weeklyTemp[i];
                coldestDayIndex = i;
            }
        }
        System.out.printf("Coldest day was %s, the temperature was: %.2f%n", weekDays[coldestDayIndex], lowestTemp);

        for (double temp : weeklyTemp) {
            if (temp > 20) {
                daysOver20 ++;
            }
        }

        System.out.println("Days over 20°C: " + daysOver20);
        System.out.println("===Temperatures of the week===");

        for (double temp : weeklyTemp ) {
            System.out.println(temp);
        }
    }
}
