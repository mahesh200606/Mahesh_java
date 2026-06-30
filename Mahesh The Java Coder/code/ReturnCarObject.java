public class ReturnCarObject {
    static class Car {
        String model;
        double price;
        Car(String m,double p) {
            model=m;
            price=p;
        }
    }
    static Car createCar() {
        return new Car("Nexon",1200000);
    }
    public static void main(String[] args) {
        Car c=createCar();
        System.out.println(c.model+" "+c.price);
    }
}
