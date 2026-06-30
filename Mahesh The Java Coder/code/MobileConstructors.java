public class MobileConstructors {
    static class Mobile {
        String brand, model;
        double price;
        Mobile(String brand, String model, double price) {
            this.brand = brand;
            this.model = model;
            this.price = price;
        }
        Mobile(String brand, String model) {
            this(brand, model, 10000);
        }
        void displayMobile() {
            System.out.println(brand + " " + model + " - " + price);
        }
    }
    public static void main(String[] args) {
        new Mobile("Samsung", "S24", 75000).displayMobile();
        new Mobile("Nokia", "G42").displayMobile();
    }
}
