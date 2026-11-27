package Design_Pattern.Creational.Factory_Pattern;

import java.util.Map;

public class NotificationService {  /// Spring Boot factory pattern.
    private final Map<String, Notification> notificationMap;

    public NotificationService(Map<String, Notification> notificationMap){
        this.notificationMap = notificationMap;
    }

    public void send(String type, String message){
        Notification notification = notificationMap.get(type);

        if(notification == null){
            throw new IllegalArgumentException("Unsupported notification type");
        }
        notification.sent(message);
    }
}
