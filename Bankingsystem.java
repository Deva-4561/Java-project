import java.util.Scanner;

class BankAccount {
    private String name;
    private int accountNumber;
    private double balance;
    private int pin;

    public BankAccount(String name, int accountNumber, int pin) {
        this.name = name;
        this.accountNumber = accountNumber;
        this.pin = pin;
        this.balance = 0.0;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public String getName() {
        return name;
    }

    public boolean verifyPin(int enteredPin) {
        return this.pin == enteredPin;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit successful.");
        } else {
            System.out.println("Invalid amount.");
        }
    }

    public void withdraw(double amount) {
        if (amount > balance) {
            System.out.println("Insufficient balance.");
        } else if (amount <= 0) {
            System.out.println("Invalid amount.");
        } else {
            balance -= amount;
            System.out.println("Withdrawal successful.");
        }
    }

    public void checkBalance() {
        System.out.println("Current Balance: " + balance);
    }
}

public class Bankingsystem {
    static Scanner sc = new Scanner(System.in);
    static BankAccount[] accounts = new BankAccount[100];
    static int count = 0;

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n--- BANKING SYSTEM ---");
            System.out.println("1. Create Account");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    createAccount();
                    break;
                case 2:
                    login();
                    break;
                case 3:
                    System.out.println("Thank you!");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 3);
    }

    public static void createAccount() {
        if (count >= accounts.length) {
            System.out.println("Bank is full. Cannot create more accounts.");
            return;
        }

        sc.nextLine();
        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Account Number: ");
        int accNo = sc.nextInt();

        System.out.print("Set PIN: ");
        int pin = sc.nextInt();

        accounts[count] = new BankAccount(name, accNo, pin);
        count++;

        System.out.println("Account created successfully!");
    }

    public static void login() {
        System.out.print("Enter Account Number: ");
        int accNo = sc.nextInt();

        BankAccount user = null;

        for (int i = 0; i < count; i++) {
            if (accounts[i].getAccountNumber() == accNo) {
                user = accounts[i];
                break;
            }
        }

        if (user == null) {
            System.out.println("Account not found.");
            return;
        }

        System.out.print("Enter PIN: ");
        int pin = sc.nextInt();

        if (user.verifyPin(pin)) {
            System.out.println("Login successful. Welcome " + user.getName());
            userMenu(user);
        } else {
            System.out.println("Incorrect PIN.");
        }
    }

    public static void userMenu(BankAccount user) {
        int choice;

        do {
            System.out.println("\n--- USER MENU ---");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Logout");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter amount: ");
                    double dep = sc.nextDouble();
                    user.deposit(dep);
                    break;

                case 2:
                    System.out.print("Enter amount: ");
                    double wit = sc.nextDouble();
                    user.withdraw(wit);
                    break;

                case 3:
                    user.checkBalance();
                    break;

                case 4:
                    System.out.println("Logged out.");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 4);
    }
}