public class OrderNotificationService {

    private final NotificationService notifications;

    public OrderNotificationService(
            NotificationService notifications) {
        this.notifications = notifications;
    }

    public void sendOrderConfirmation(Order order) {
        String message =
            "Order confirmed: " + order.getId();

        notifications.sendEmail(message);
    }
}