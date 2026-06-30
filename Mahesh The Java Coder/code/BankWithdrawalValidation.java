import java.util.Scanner;
public class BankWithdrawalValidation {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        double balance=s.nextDouble(),amount=s.nextDouble();
        try {
            if(amount>balance)throw new Exception("Insufficient balance.");
            System.out.println("Remaining balance: "+(balance-amount));
        }
        catch(Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
