public class MethodOverloading {
    static void display(String value) {
        System.out.println("String: " + value);
    }
    static void display(int value) {
        System.out.println("Integer: " + value);
    }
    public static void main(String[] args) {
        display("Java");
        display(25);
    }
}
