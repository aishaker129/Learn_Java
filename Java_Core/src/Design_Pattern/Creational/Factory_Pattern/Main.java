package Design_Pattern.Creational.Factory_Pattern;

public class Main {
    public static void main(String[] args) {
        Notification notification = NotificationFactory.create("sms");
        notification.sent("Hello!!");
    }
}
