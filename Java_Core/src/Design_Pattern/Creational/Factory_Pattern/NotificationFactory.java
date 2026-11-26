package Design_Pattern.Creational.Factory_Pattern;

public class NotificationFactory {
    public static Notification create(String type){
        return switch (type.toUpperCase()){
            case "EMAIL" -> new EmailNotification();
            case "SMS" -> new SMSNotification();
            case "PUSH" -> new PushNotification();
            default -> throw new IllegalArgumentException(
                    "Unknown Notification type: "+ type
            );
        };
    }
}
