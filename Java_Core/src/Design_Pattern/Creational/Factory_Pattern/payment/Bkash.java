package Design_Pattern.Creational.Factory_Pattern.payment;

public class Bkash implements Payment{
    @Override
    public void pay(double amount) {
        System.out.println("Bkash payment: "+amount);
    }
}
