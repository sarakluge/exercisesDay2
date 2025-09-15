import java.util.Scanner;




public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        boolean runMenu = true;
        int choice;
        System.out.println("Detta är första dagens uppgifter på javakursen");

        while (runMenu) {
            System.out.println("\n=== UPPGIFTER ===");
            System.out.println("1. Temperaturanalys");
            System.out.println("2. ");
            System.out.println("3. ");
            System.out.println("4. ");
            System.out.println("5. ");
            System.out.println("0. Avsluta");

            try {
                choice = scanner.nextInt();
            } catch (Exception e) {
                System.out.println("Fel inmatning (" + e + ")");
                choice = -1;
            }
            scanner.nextLine();
            switch (choice) {
                case 1 -> TempAnalysis.analyzeTemp();
               // case 2 -> ;
                //case 3 -> ;
                //case 4 -> ;
               // case 5 -> ;
                case 0 -> runMenu = false;
                default -> System.out.println("Alternativet saknas");
            }
        }
    }
}