import java.util.Scanner;

public class first {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // check market time
        int currentHour = 12;

        if (currentHour == 12) {
            System.out.println("Market is open for you at 12 noon.");

            // check availability of food items
            System.out.print("Is yam available? (yes/no): ");
            String yamAvailable = sc.nextLine().trim();

            if (yamAvailable.equalsIgnoreCase("yes")) {
                System.out.println("Purchase yam.");
            } else {
                System.out.print("Is rice available? (yes/no): ");
                String riceAvailable = sc.nextLine().trim();

                System.out.print("Is beans available? (yes/no): ");
                String beansAvailable = sc.nextLine().trim();

                boolean riceYes = riceAvailable.equalsIgnoreCase("yes");
                boolean beansYes = beansAvailable.equalsIgnoreCase("yes");

                if (riceYes && beansYes) {
                    System.out.println("Purchase both rice and beans.");
                } else if (riceYes) {
                    System.out.println("Purchase rice only.");
                } else if (beansYes) {
                    System.out.println("Purchase beans only.");
                } else {
                    System.out.println("No items available (yam, rice, beans).");
                    System.out.println("Return home at 5pm instead.");
                }
            }
        } else {
            System.out.println("It’s not yet 12 noon. Stay at home.");
        }

        sc.close();
    }
}
