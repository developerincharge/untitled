package oops;

public class ObjectOrientedProgrammingParadigm {
    private String accountNumber;
    private double balance;

    public ObjectOrientedProgrammingParadigm(String accountNumber, double initialBalance) {
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
        } else {
            System.out.println("Insufficient funds!");
        }
    }

    public static void main(String[] args) {
        ObjectOrientedProgrammingParadigm account = new ObjectOrientedProgrammingParadigm("123456789", 1000.0);

        System.out.println("Account Number: " + account.getAccountNumber());
        System.out.println("Initial Balance: " + account.getBalance());

        account.deposit(500.0);
        System.out.println("Balance after deposit: " + account.getBalance());

        account.withdraw(200.0);
        System.out.println("Balance after withdrawal: " + account.getBalance());

        account.withdraw(1400.0);
        System.out.println("Balance after withdrawal: " + account.getBalance());
    }
}


