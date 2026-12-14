public class Account {
    private int balance;

    public Account(int initialBalance) {
        this.balance = initialBalance;
    }

    public void withdraw(int amount) {
        if (amount > balance) {
            throw new InsufficientFundsException(amount, balance);
        }
        this.balance -= amount;
    }

    public int getBalance() {
        return balance;
    }
}
