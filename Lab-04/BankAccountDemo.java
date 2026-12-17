public class BankAccountDemo {
    public static void main(String[] args) {
        BankAccount[] accs = {
                new BankAccount("เต๋า", "111-1-11111-1", "กสิกรไทย", 1000),
                new BankAccount("เฟีย", "222-2-22222-2", "ไทยพาณิชย์", 2000),
                new BankAccount("คิว", "333-3-33333-3", "กรุงเทพ", 500)
        };

        for (BankAccount acc : accs) {
            System.out.println("บัญชี: " + acc.getAccountName());
            System.out.println("เลขที่บัญชี: " + acc.getAccountNumber());
            System.out.println("ธนาคาร: " + acc.getBankName());
            acc.deposit(500);
            acc.withdraw(200);
            System.out.println("ยอดเงินคงเหลือ: " + acc.getBalance() + " บาท\n---");
        }
    }
}