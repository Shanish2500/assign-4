package Assign4;

abstract class Payment {

    abstract void processPayment();

}

class UPIPayment extends Payment {

    void processPayment() {
        System.out.println("UPI payment processing");
    }
}

class CreditCardPayment extends Payment {

    void processPayment() {
        System.out.println("Credit card payment processing");
    }
}

public class PaymentApplication {

    public static void main(String[] args) {

        Payment p;

        p = new UPIPayment();
        p.processPayment();

        p = new CreditCardPayment();
        p.processPayment();

    }
}