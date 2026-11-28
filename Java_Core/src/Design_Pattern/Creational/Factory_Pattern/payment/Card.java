package Design_Pattern.Creational.Factory_Pattern.payment;

public class Card implements Payment{
    @Override
    public void pay(double amount) {
        System.out.println("Card payment: "+amount);
    }
}
