public class UpdateBankBalance {
    static class BankAccount {
        double balance;
        BankAccount(double b) {
            balance=b;
        }
    }
    static void deposit(BankAccount a,double amount) {
        if (amount > 0) {
            a.balance += amount;
        }
    }
    public static void main(String[] args) {
        BankAccount a=new BankAccount(10000);
        deposit(a,2500);
        System.out.println("Balance: "+a.balance);
    }
}
