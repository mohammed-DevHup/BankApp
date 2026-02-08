class SavingsAccount extends Account {
    private static final int MIN_BALANCE = 1000;

    public SavingsAccount(String name, int accountNumber, int balance) {
        super(name, accountNumber, balance);
    }

    @Override
    public int getMinBalance() {
        return MIN_BALANCE;
    }

    @Override
    public void display() {
        System.out.println("Savings Account - Name: " + name + ", Number: " + accountNumber + ", Balance: " + balance);
    }
}

