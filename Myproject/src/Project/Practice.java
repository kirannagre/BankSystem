package Project;
import java.util.*;

// 👇 Single file with all classes
public class Practice {

    // ======== Abstract Class (Abstraction + Encapsulation) ========
    abstract static class BankAccount {
        private String accountHolder; // Encapsulation
        private double balance;       // Encapsulation

        public BankAccount(String accountHolder, double balance) {
            this.accountHolder = accountHolder;
            this.balance = balance;
        }

        public String getAccountHolder() {
            return accountHolder;
        }

        public double getBalance() {
            return balance;
        }

        protected void setBalance(double balance) {
            this.balance = balance;
        }

        // Abstract methods (Abstraction + Polymorphism)
        abstract void deposit(double amount);
        abstract void withdraw(double amount);

        public void displayBalance() {
            System.out.println(accountHolder + " ka current balance: " + balance);
        }
    }

    // ======== SavingAccount (Inheritance + Polymorphism) ========
    static class SavingAccount extends BankAccount {
        private double interestRate;

        public SavingAccount(String accountHolder, double balance, double interestRate) {
            super(accountHolder, balance);
            this.interestRate = interestRate;
        }

        @Override
        void deposit(double amount) {
            setBalance(getBalance() + amount);
            System.out.println(amount + " deposited in Saving Account. New balance: " + getBalance());
        }

        @Override
        void withdraw(double amount) {
            if (amount <= getBalance()) {
                setBalance(getBalance() - amount);
                System.out.println(amount + " withdrawn from Saving Account. New balance: " + getBalance());
            } else {
                System.out.println("Insufficient balance in Saving Account!");
            }
        }

        public void addInterest() {
            double interest = getBalance() * interestRate / 100;
            setBalance(getBalance() + interest);
            System.out.println("Interest added: " + interest + ". New balance: " + getBalance());
        }
    }

    // ======== CurrentAccount (Inheritance + Polymorphism) ========
    static class CurrentAccount extends BankAccount {
        private double overdraftLimit;

        public CurrentAccount(String accountHolder, double balance, double overdraftLimit) {
            super(accountHolder, balance);
            this.overdraftLimit = overdraftLimit;
        }

        @Override
        void deposit(double amount) {
            setBalance(getBalance() + amount);
            System.out.println(amount + " deposited in Current Account. New balance: " + getBalance());
        }

        @Override
        void withdraw(double amount) {
            if (amount <= getBalance() + overdraftLimit) {
                setBalance(getBalance() - amount);
                System.out.println(amount + " withdrawn from Current Account. New balance: " + getBalance());
            } else {
                System.out.println("Withdrawal exceeds overdraft limit!");
            }
        }
    }

    // ======== Main Method (User Interaction + Polymorphism) ========
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankAccount account = null;

        System.out.println("=== Welcome to the Bank System ===");
        System.out.print("Enter your pin: ");
        String name = sc.nextLine();

        System.out.print("Choose account type (1. Saving, 2. Current): ");
        int choice = sc.nextInt();

        if (choice == 1) {
            System.out.print("Enter initial balance: ");
            double bal = sc.nextDouble();
            System.out.print("Enter interest rate: ");
            double rate = sc.nextDouble();
            account = new SavingAccount(name, bal, rate);
        } else if (choice == 2) {
            System.out.print("Enter initial balance: ");
            double bal = sc.nextDouble();
            System.out.print("Enter overdraft limit: ");
            double limit = sc.nextDouble();
            account = new CurrentAccount(name, bal, limit);
        } else {
            System.out.println("Invalid choice!");
            return;
        }

        int option;
        do {
            System.out.println("\n=== MENU ===");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Display Balance");
            if (account instanceof SavingAccount)
                System.out.println("4. Add Interest");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");
            option = sc.nextInt();

            switch (option) {
                case 1 -> {
                    System.out.print("Enter amount to deposit: ");
                    double amt = sc.nextDouble();
                    account.deposit(amt);
                }
                case 2 -> {
                    System.out.print("Enter amount to withdraw: ");
                    double amt = sc.nextDouble();
                    account.withdraw(amt);
                }
                case 3 -> account.displayBalance();
                case 4 -> {
                    if (account instanceof SavingAccount sa) {
                        sa.addInterest();
                    } else {
                        System.out.println("Interest not applicable for Current Account.");
                    }
                }
                case 0 -> System.out.println("Thank you for banking with us!");
                default -> System.out.println("Invalid option!");
            }

        } while (option != 0);

        sc.close();
    }
}
