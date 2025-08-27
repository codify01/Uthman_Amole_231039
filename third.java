import java.util.Scanner;

public class third {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Welcome to MTN USSD Menu");
        System.out.println("1. Buy Data");
        System.out.println("2. Check Balance");
        System.out.println("3. Recharge Airtime");
        System.out.println("4. Exit");

        System.out.print("Select an option: ");
        int choice = input.nextInt();

        switch (choice) {
            case 1:
                System.out.println("\nDATA PLANS");
                System.out.println("1. 1GB - N500");
                System.out.println("2. 2GB - N1000");
                System.out.println("3. 5GB - N2000");
                System.out.print("Choose a plan: ");
                int plan = input.nextInt();
                System.out.println("✅ You have successfully subscribed to Plan " + plan);
                break;

            case 2:
                System.out.println("\nYour Balance is: N1,200.50");
                break;

            case 3:
                System.out.print("\nEnter recharge PIN: ");
                long pin = input.nextLong();
                System.out.println("✅ Recharge successful! N500 credited.");
                break;

            case 4:
                System.out.println("Thank you for using MTN USSD. Goodbye!");
                break;

            default:
                System.out.println("❌ Invalid option. Try again.");
        }

        input.close();
    }
}
