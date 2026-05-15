import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ATMService atm = new ATMService();

        int mainChoice;

        do {

            System.out.println("\n===== BANK MANAGEMENT SYSTEM =====");

            System.out.println("1. Create Account");

            System.out.println("2. Login");

            System.out.println("3. Exit");

            System.out.print("Choose Option: ");

            mainChoice = sc.nextInt();

            sc.nextLine();

            switch(mainChoice) {

                case 1:

                    System.out.print(
                            "Enter Account Number: "
                    );

                    String newAccNo =
                            sc.nextLine();

                    System.out.print(
                            "Enter Name: "
                    );

                    String name =
                            sc.nextLine();

                    System.out.print(
                            "Create 4-digit PIN: "
                    );

                    int newPin =
                            sc.nextInt();

                    System.out.print(
                            "Enter Initial Balance: ₹"
                    );

                    double initialBalance =
                            sc.nextDouble();

                    atm.createAccount(
                            newAccNo,
                            name,
                            newPin,
                            initialBalance
                    );

                    break;

                case 2:

                    System.out.print(
                            "Enter Account Number: "
                    );

                    String accountNumber =
                            sc.nextLine();

                    System.out.print(
                            "Enter PIN: "
                    );

                    int pin =
                            sc.nextInt();

                    boolean loginSuccess =
                            atm.authenticate(
                                    accountNumber,
                                    pin
                            );

                    if(loginSuccess) {

                        System.out.println(
                                "\nLogin Successful"
                        );

                        int choice;

                        do {

                            System.out.println(
                                    "\n===== ATM MENU ====="
                            );

                            System.out.println(
                                    "1. Check Balance"
                            );

                            System.out.println(
                                    "2. Deposit"
                            );

                            System.out.println(
                                    "3. Withdraw"
                            );

                            System.out.println(
                                    "4. Transaction History"
                            );

                            System.out.println(
                                    "5. Exit"
                            );

                            System.out.print(
                                    "Choose Option: "
                            );

                            choice = sc.nextInt();

                            switch(choice) {

                                case 1:

                                    atm.checkBalance(
                                            accountNumber
                                    );

                                    break;

                                case 2:

                                    System.out.print(
                                            "Enter Deposit Amount: ₹"
                                    );

                                    double depositAmount =
                                            sc.nextDouble();

                                    atm.deposit(
                                            accountNumber,
                                            depositAmount
                                    );

                                    break;

                                case 3:

                                    System.out.print(
                                            "Enter Withdrawal Amount: ₹"
                                    );

                                    double withdrawAmount =
                                            sc.nextDouble();

                                    atm.withdraw(
                                            accountNumber,
                                            withdrawAmount
                                    );

                                    break;

                                case 4:

                                    atm.showTransactionHistory(
                                            accountNumber
                                    );

                                    break;

                                case 5:

                                    System.out.println(
                                            "Thank You For Using ATM"
                                    );

                                    break;

                                default:

                                    System.out.println(
                                            "Invalid Choice"
                                    );

                            }

                        } while(choice != 5);

                    }
                    else {

                        System.out.println(
                                "Invalid Account Number or PIN"
                        );

                    }

                    break;

                case 3:

                    System.out.println(
                            "Thank You"
                    );

                    break;

                default:

                    System.out.println(
                            "Invalid Choice"
                    );

            }

        } while(mainChoice != 3);

        sc.close();
    }
}