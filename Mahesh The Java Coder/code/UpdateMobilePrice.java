public class UpdateMobilePrice {
    static class Mobile {
        double price;
        Mobile(double p) {
            price=p;
        }
    }
    static void applyDiscount(Mobile m,double percent) {
        m.price-=m.price*percent/100;
    }
    public static void main(String[] args) {
        Mobile m=new Mobile(30000);
        applyDiscount(m,10);
        System.out.println("Price: "+m.price);
    }
}
