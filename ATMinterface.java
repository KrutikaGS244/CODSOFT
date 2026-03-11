package student;

import java.util.Scanner;

class ATMinterface 
{
    double balance = 10000;   // Initial balance

    // Check Balance
    void checkBalance() {
        System.out.println("Your Balance:" + balance);
    }

    // Deposit Money
    void deposit(double amount) {
        balance = balance + amount;
        System.out.println( amount + " Deposited Successfully");
    }

    // Withdraw Money
    void withdraw(double amount) {
        if (amount > balance) {
            System.out.println("Insufficient Balance!");
        } else {
            balance = balance - amount;
            System.out.println( amount + " Withdrawn Successfully");
        }
    }
}

 class mains
 {
        public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ATMinterface atm = new ATMinterface();

        int choice;

        do {
            System.out.println("\n--- ATM MENU ---");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    atm.checkBalance();
                    break;

                case 2:
                    System.out.print("Enter amount to deposit: ");
                    double deposit = sc.nextDouble();
                    atm.deposit(deposit);
                    break;

                case 3:
                    System.out.print("Enter amount to withdraw: ");
                    double withdraw = sc.nextDouble();
                    atm.withdraw(withdraw);
                    break;

                case 4:
                    System.out.println("Thank you for using ATM!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 4);

        sc.close();
    }
}
