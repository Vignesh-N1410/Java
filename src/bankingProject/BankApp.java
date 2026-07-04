package bankingProject;


import java.util.Scanner;

public class BankApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Service service = new Service();

        System.out.println("===== Online Banking System =====");

       Model user = service.login();

        if (user == null) {
            System.out.println("Exiting...");
            return;
        }

        System.out.println("Welcome " + user.getName());

        while (true) {
            System.out.println("\n1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    service.checkBalance(user.getAccountNo());
                    break;
                case 2:
                    service.deposit(user.getAccountNo());
                    break;
                case 3:
                    service.withdraw(user.getAccountNo());
                    break;
                case 4:
                    System.out.println("Thank you for banking!");
                    System.exit(0);
                default:
                    System.out.println("Invalid Option");
            }
        }
    }
}

