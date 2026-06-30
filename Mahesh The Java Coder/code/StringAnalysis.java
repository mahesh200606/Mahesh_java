import java.util.Scanner;
public class StringAnalysis {
    public static void main(String[] args) {
        String text=new Scanner(System.in).nextLine();
        int vowels=0,consonants=0;
        for (char c : text.toLowerCase().toCharArray()) {
            if (Character.isLetter(c)) {
                if ("aeiou".indexOf(c) >= 0) {
                    vowels++;
                } else {
                    consonants++;
                }
            }
        }
        System.out.println("Vowels: "+vowels+"\nConsonants: "+consonants+"\nReverse: "+new StringBuilder(text).reverse());
    }
}
