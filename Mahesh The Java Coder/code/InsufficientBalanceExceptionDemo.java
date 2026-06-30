import java.util.Scanner;
public class InsufficientBalanceExceptionDemo {
    static class InsufficientBalanceException extends Exception {
        InsufficientBalanceException(String m) {
            super(m);
        }
    }
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        double balance=s.nextDouble(),amount=s.nextDouble();
        try {
            if(amount>balance)throw new InsufficientBalanceException("Insufficient balance.");
            System.out.println("Balance: "+(balance-amount));
        }
        catch(InsufficientBalanceException e) {
            System.out.println(e.getMessage());
        }
    }
}
