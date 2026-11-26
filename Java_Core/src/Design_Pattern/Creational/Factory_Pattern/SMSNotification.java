package Design_Pattern.Creational.Factory_Pattern;

public class SMSNotification implements Notification{
    @Override
    public void sent(String message) {
        System.out.println("Sending SMS: "+message);
    }
}
