import java.util.Scanner;

class BankAccount {
    private int accountNumber;
    private String accountHolder;
    private double balance;

    BankAccount(int accountNumber, String accountHolder, double openingBalance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = openingBalance;
    }

    int getAccountNumber() {
        return accountNumber;
    }

    void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit successful.");
        } else {
            System.out.println("Enter a valid deposit amount.");
        }
    }

    void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Enter a valid withdrawal amount.");
        } else if (amount > balance) {
            System.out.println("Insufficient balance.");
        } else {
            balance -= amount;
            System.out.println("Withdrawal successful.");
        }
    }

    void displayDetails() {
        System.out.println("Account Number : " + accountNumber);
        System.out.println("Account Holder : " + accountHolder);
        System.out.printf("Balance        : %.2f%n", balance);
    }
}

public class BankAccountManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of bank accounts: ");
        int n = sc.nextInt();
        if (n <= 0) {
            System.out.println("Number of accounts must be positive.");
            sc.close();
            return;
        }

        BankAccount[] accounts = new BankAccount[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\\nEnter details for account " + (i + 1));
            System.out.print("Account number: ");
            int number = sc.nextInt();
            sc.nextLine();
            System.out.print("Account holder name: ");
            String name = sc.nextLine();
            System.out.print("Opening balance: ");
            double balance = sc.nextDouble();

            while (balance < 0) {
                System.out.print("Opening balance cannot be negative. Enter again: ");
                balance = sc.nextDouble();
            }
            accounts[i] = new BankAccount(number, name, balance);
        }

        int choice;
        do {
            System.out.println("\\n--- BANK ACCOUNT MENU ---");
            System.out.println("1. Display all accounts");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            if (choice == 1) {
                for (BankAccount account : accounts) {
                    System.out.println();
                    account.displayDetails();
                }
            } else if (choice == 2 || choice == 3) {
                System.out.print("Enter account number: ");
                int number = sc.nextInt();
                BankAccount selected = findAccount(accounts, number);

                if (selected == null) {
                    System.out.println("Account not found.");
                } else {
                    System.out.print("Enter amount: ");
                    double amount = sc.nextDouble();
                    if (choice == 2) {
                        selected.deposit(amount);
                    } else {
                        selected.withdraw(amount);
                    }
                }
            } else if (choice != 4) {
                System.out.println("Invalid choice.");
            }
        } while (choice != 4);

        System.out.println("Thank you for using the bank account system.");
        sc.close();
    }

    static BankAccount findAccount(BankAccount[] accounts, int number) {
        for (BankAccount account : accounts) {
            if (account.getAccountNumber() == number) {
                return account;
            }
        }
        return null;
    }
}
