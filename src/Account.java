abstract class Account {
    protected String name;
    protected int accountNumber;
    protected int balance;

    public Account(String name, int accountNumber, int balance) {
        this.name = name;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public int getBalance() {
        return balance;
    }

    public void deposit(int amount) {
        balance += amount;
    }

   
    public boolean withdraw(int amount) {
        if (balance - amount >= getMinBalance()) {
            balance -= amount;
            return true;
        }
        return false;
    }

    public abstract int getMinBalance(); 

    public abstract void display(); 
}
