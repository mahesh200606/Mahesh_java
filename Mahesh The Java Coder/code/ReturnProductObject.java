public class ReturnProductObject {
    static class Product {
        String name;
        double price;
        Product(String n,double p) {
            name=n;
            price=p;
        }
    }
    static Product createProduct() {
        return new Product("Laptop",65000);
    }
    public static void main(String[] args) {
        Product p=createProduct();
        System.out.println(p.name+" "+p.price);
    }
}
