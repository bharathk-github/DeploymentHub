package hub.notification;

public class MessageNotification implements Notification {
    @Override
    public void notifyUser() {
        System.out.println("Notifying user via Message");
    }
}
