public class BankAccountDemo {
    public static void main(String[] args) {
        BankAccount[] accs = {
                new BankAccount("เต๋า", 1000),
                new BankAccount("เฟีย", 2000),
                new BankAccount("คิว", 500)
        };

        for (BankAccount acc : accs) {
            System.out.println("บัญชี: " + acc.getAccountName());
            acc.deposit(500);
            acc.withdraw(200);
            System.out.println("ยอดเงินคงเหลือ: " + acc.getBalance() + " บาท\n---");
        }
    }
}