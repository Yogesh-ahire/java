import java.util.Scanner;

public class ATMSimulator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double balence = 10000.000;
        System.out.println("=======================================");
        System.out.println("     WELCOME TO JAVA ATM SIMULATOR");
        System.out.println("=======================================");

        while (true) {
            System.out.println("\n------ MAIN MENU ------");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");
            System.out.print("Enter your choice (1-4): ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter the amount to deposite: ");
                    double depositAmount = sc.nextDouble();

                    if (depositAmount <= 0) {
                        System.out.println("Invalide entry");
                        continue;
                    } else {
                        balence += depositAmount;
                        System.out.println("your new balance = " + balence);
                    }
                    break;

                case 2:
                    System.out.print("enter amount to withdraw: ");
                    double withdrawAmount = sc.nextDouble();

                    if (withdrawAmount > balence) {
                        System.out.println("Insufficient Balence");
                        continue;
                    } else if (withdrawAmount < 500) {
                        System.out.println("withdraw amount must be greater than 500");
                        continue;
                    } else {
                        balence -= withdrawAmount;
                        System.out.println("your new balance = " + balence);

                    }
                    break;

                case 3: 
                    System.out.println("your balence = " + balence);

                case 4:
                    System.out.println("Thanks for using ATM");
                    return;

                default:
                    System.out.println("invalid Input");
            }
        }
    }
}