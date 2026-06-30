public class LibraryBookModification {
    static class Book {
        String title;
        boolean issued;
        Book(String t) {
            title=t;
        }
    }
    static class Library {
        Book issue(Book b) {
            b.issued=true;
            return b;
        }
    }
    public static void main(String[] args) {
        Book b=new Library().issue(new Book("Java Basics"));
        System.out.println(b.title+" issued: "+b.issued);
    }
}
