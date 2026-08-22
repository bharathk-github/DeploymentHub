package hub.notification;

public class MailNotification implements Notification {
    @Override
    public void notifyUser() {
        System.out.println("Notifying user via Mail");
    }
}
