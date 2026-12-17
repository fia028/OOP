public class BankAccount {
    private String accountName;
    private String accountNumber;
    private String bankName;
    private double balance;

    public BankAccount(String accountName, String accountNumber, String bankName, double balance) {
        this.accountName = accountName;
        this.accountNumber = accountNumber;
        this.bankName = bankName;
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("ฝากเงิน: " + amount + " บาท");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("ถอนเงิน: " + amount + " บาท");
        } else {System.out.println("ยอดเงินไม่เพียงพอ");}
    }
    public double getBalance() {return balance;}
    public String getAccountName() {return accountName;}
    public String getAccountNumber() {return accountNumber;}
    public String getBankName() {return bankName;}
}