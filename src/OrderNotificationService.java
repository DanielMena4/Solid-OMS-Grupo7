public class OrderNotificationService {

    private final EmailSender emailSender;

    public OrderNotificationService(EmailSender emailSender) {
        this.emailSender = emailSender;
    }

    public void sendOrderConfirmation(Order order) {
        String message =
            "Order confirmed: " + order.getId();

        emailSender.sendEmail(message);
    }
}