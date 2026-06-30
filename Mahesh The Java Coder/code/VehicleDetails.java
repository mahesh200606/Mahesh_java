public class VehicleDetails {
    static class Vehicle {
        private String brand;
        protected int speed;
        String fuelType;
        Vehicle() {
            this("Unknown", 0, "Unknown");
        }
        Vehicle(String brand, int speed, String fuelType) {
            setDetails(brand, speed, fuelType);
        }
        public void setDetails(String brand, int speed, String fuelType) {
            this.brand = brand;
            this.speed = speed;
            this.fuelType = fuelType;
        }
        public void displayDetails() {
            System.out.println("Brand: " + brand + ", Speed: " + speed + ", Fuel: " + fuelType);
        }
    }
    public static void main(String[] args) {
        Vehicle first = new Vehicle();
        first.setDetails("Tata", 120, "Electric");
        Vehicle second = new Vehicle("Honda", 100, "Petrol");
        first.displayDetails();
        second.displayDetails();
    }
}
