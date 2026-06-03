import java.util.Scanner;

public class Bank_account {

    int balance;

    void deposit(int depositAmount) {

        System.out.println("Current Balance: " + balance);
        System.out.println("Deposit Amount: " + depositAmount);

        balance = balance + depositAmount;

        System.out.println("Updated Balance: " + balance);
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Bank_account account = new Bank_account();

        System.out.println("Enter Current Balance:");
        account.balance = scanner.nextInt();

        System.out.println("Enter Deposit Amount:");
        int depositAmount = scanner.nextInt(); // local variable

        account.deposit(depositAmount);

        scanner.close();
    }
}