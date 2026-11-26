package Design_Pattern.Creational.Factory_Pattern;

public class EmailNotification implements Notification{
    @Override
    public void sent(String message) {
        System.out.println("Sending Email: "+message);
    }
}
