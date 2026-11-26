package Design_Pattern.Creational.Factory_Pattern;

public class PushNotification implements Notification{
    @Override
    public void sent(String message) {
        System.out.println("Sending Push : "+message);
    }
}
