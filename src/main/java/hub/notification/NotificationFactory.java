package hub.notification;


public class NotificationFactory {

    public static Notification getNotification(NotificationType type) {
        return switch (type) {
            case EMAIL -> new MailNotification();
            case SMS -> new MessageNotification();
        };
    }
}
