public class ReturnBankAccountObject {
    static class BankAccount {
        long accountNumber;
        double balance;
        BankAccount(long n,double b) {
            accountNumber=n;
            balance=b;
        }
    }
    static BankAccount createAccount() {
        return new BankAccount(123456789L,25000);
    }
    public static void main(String[] args) {
        BankAccount a=createAccount();
        System.out.println(a.accountNumber+" "+a.balance);
    }
}
