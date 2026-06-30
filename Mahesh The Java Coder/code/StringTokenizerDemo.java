import java.util.*;
public class StringTokenizerDemo {
    public static void main(String[] args) {
        StringTokenizer tokens=new StringTokenizer(new Scanner(System.in).nextLine());
        System.out.println("Total words: "+tokens.countTokens());
        while(tokens.hasMoreTokens()) {
            String word=tokens.nextToken();
            System.out.println(word+" - length: "+word.length());
        }
    }
}
