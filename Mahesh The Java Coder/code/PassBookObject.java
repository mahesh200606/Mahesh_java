public class PassBookObject {
    static class Book {
        String title, author;
        Book(String t, String a) {
            title=t;
            author=a;
        }
    }
    static void display(Book b) {
        System.out.println(b.title + " by " + b.author);
    }
    public static void main(String[] args) {
        display(new Book("Wings of Fire", "A. P. J. Abdul Kalam"));
    }
}
