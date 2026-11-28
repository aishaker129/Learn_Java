package Design_Pattern.Creational.Factory_Pattern.payment;

public class Client {
    static void main() {
        Payment pay = PaymentFactory.create("bkash");
        pay.pay(1000);

    }
}
