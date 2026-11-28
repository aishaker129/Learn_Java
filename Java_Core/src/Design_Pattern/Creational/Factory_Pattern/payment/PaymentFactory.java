package Design_Pattern.Creational.Factory_Pattern.payment;

public class PaymentFactory {
    public static Payment create(String type){
        Payment method = null;
        switch (type.toUpperCase()){
            case "BKASH" -> method = new Bkash();
            case "CARD" -> method = new Card();
            default -> throw new IllegalArgumentException("Unknown payment method "+type);
        };
        return method;
    }
}
