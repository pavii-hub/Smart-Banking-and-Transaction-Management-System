
package banking;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("================================");
        System.out.println("   SMART BANKING SYSTEM");
        System.out.println("================================");

        System.out.println("1. Create Account");
        System.out.println("2. Deposit Money");
        System.out.println("3. Withdraw Money");
        System.out.println("4. Check Balance");
        System.out.println("5. Exit");

        System.out.print("Enter your choice: ");

        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                System.out.println("Create Account Selected");
                break;

            case 2:
                System.out.println("Deposit Money Selected");
                break;

            case 3:
                System.out.println("Withdraw Money Selected");
                break;

            case 4:
                System.out.println("Check Balance Selected");
                break;

            case 5:
                System.out.println("Thank you for using Smart Banking!");
                break;

            default:
                System.out.println("Invalid choice!");
        }

        sc.close();
    }
}
