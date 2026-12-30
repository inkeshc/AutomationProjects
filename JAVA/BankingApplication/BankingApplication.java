class BankAccount {

    private double balance;

    //Constructor
    BankAccount(double balance) {
        this.balance = balance;
    }

    //check balance
    public void checkBalance() {
        System.out.println("Available balance:" + balance);
    }

    //Deposit Money
    public void depositMoney(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be greater than zero");
        }

        balance = balance + amount;
        System.out.println("Deposit Successful:" + amount);
    }

    public void withdrawMoney(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal must be greater than zero");
        }

        if (amount > balance) {
            throw new ArithmeticException(
                    "Insufficient balance. You don't have enough balance to perform transaction."
            );
        }

        balance = balance - amount;
        System.out.println("Withdrawal successful: " + amount);
    }
}

public class BankingApplication {
    public static void main(String[] args) {
        BankAccount account1 = new BankAccount(10000);
        System.out.println("----- Banking Application -----");
        account1.checkBalance();

        //SuccessFul Deposit
        try {
            account1.depositMoney(5000);
        } catch (IllegalArgumentException e) {
            System.out.println("Deposit Failed: " + e.getMessage());
        }

        //Failed Withdrawal
        try {
            account1.withdrawMoney(20000);
        } catch (ArithmeticException e) {
            System.out.println("Transaction Failed: " + e.getMessage());
        }

        //Check final balance
        account1.checkBalance();
    }
}
