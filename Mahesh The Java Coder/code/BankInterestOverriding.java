public class BankInterestOverriding {
    static class Bank {
        double getInterestRate() {
            return 0;
        }
    }
    static class SBI extends Bank {
        @Override double getInterestRate() {
            return 6.5;
        }
    }
    static class HDFC extends Bank {
        @Override double getInterestRate() {
            return 7.0;
        }
    }
    static class ICICI extends Bank {
        @Override double getInterestRate() {
            return 6.8;
        }
    }
    public static void main(String[] args) {
        System.out.println("SBI: " + new SBI().getInterestRate() + "%");
        System.out.println("HDFC: " + new HDFC().getInterestRate() + "%");
        System.out.println("ICICI: " + new ICICI().getInterestRate() + "%");
    }
}
