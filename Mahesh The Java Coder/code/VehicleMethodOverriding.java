public class VehicleMethodOverriding {
    static class Vehicle {
        void start() {
            System.out.println("Vehicle starts");
        }
    }
    static class Car extends Vehicle {
        @Override void start() {
            System.out.println("Car starts with a key");
        }
    }
    static class Bike extends Vehicle {
        @Override void start() {
            System.out.println("Bike starts with a button");
        }
    }
    public static void main(String[] args) {
        new Vehicle().start();
        new Car().start();
        new Bike().start();
    }
}
