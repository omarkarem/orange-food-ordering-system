public class NotificationService {
    public void sendNotification(Customer c, String message) {
        System.out.println("sending email to: " + c.getEmail());
        System.out.println("Dear " + c.getName() + ", " + message);
    }
}
