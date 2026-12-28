Q16. Online Payment Gateway
import java.util.Scanner;
class Payment {
    double processPayment(double amount) {
        return amount;
    }
}
class UPIPayment extends Payment {
    @Override
    double processPayment(double amount) {
        double charge = amount * 0.01;
        System.out.println("Payment Method: UPI");
        System.out.println("Transaction Amount: " + amount);
        System.out.println("Additional Charge: " + charge);
        return amount + charge;
    }
}
class CardPayment extends Payment {
    @Override
    double processPayment(double amount) {
        double charge = amount * 0.02;
        System.out.println("Payment Method: CARD");
        System.out.println("Transaction Amount: " + amount);
        System.out.println("Additional Charge: " + charge);
        return amount + charge;
    }
}
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String type = sc.nextLine();
        double amount = sc.nextDouble();
        Payment p;
        if (type.equalsIgnoreCase("UPI")) {
            p = new UPIPayment();
        }
        else {
            p = new CardPayment();
        }
        double total = p.processPayment(amount);
        System.out.println("Final Amount: " + total);
    }
}
Page 1
