class SalaryAccount extends Account {
    public SalaryAccount(String name, int accountNumber, int balance) {
        super(name, accountNumber, balance);
    }

    @Override
    public int getMinBalance() {
        return 0; 
    }

    @Override
    public void display() {
        System.out.println("Salary Account - Name: " + name + ", Number: " + accountNumber + ", Balance: " + balance);
    }
}
