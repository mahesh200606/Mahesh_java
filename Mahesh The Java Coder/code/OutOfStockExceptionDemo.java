import java.util.Scanner;
public class OutOfStockExceptionDemo {
    static class OutOfStockException extends Exception {
        OutOfStockException(String m) {
            super(m);
        }
    }
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int stock=s.nextInt(),requested=s.nextInt();
        try {
            if(requested>stock)throw new OutOfStockException("Requested quantity exceeds stock.");
            System.out.println("Order accepted.");
        }
        catch(OutOfStockException e) {
            System.out.println(e.getMessage());
        }
    }
}
