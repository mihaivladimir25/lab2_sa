public class EmailNotification implements NotificationObserver {
    public void notifyUser(String message) {
        System.out.println("EMAIL: " + message);
    }
}
