import java.util.Scanner;
public class VotingAgeValidation {
    public static void main(String[] args) {
        int age=new Scanner(System.in).nextInt();
        try {
            if(age<18)throw new Exception("Not eligible to vote.");
            System.out.println("Eligible to Vote");
        }
        catch(Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
