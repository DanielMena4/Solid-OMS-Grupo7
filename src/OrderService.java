public class OrderService {

    private final OrderRepository repository;

    private final DiscountCalculator discounts =
        new DiscountCalculator();

    private final OrderNotificationService notifications =
        new OrderNotificationService(new EmailNotification());

    private final InvoiceGenerator invoices =
        new InvoiceGenerator();

    public OrderService(OrderRepository repository) {
        this.repository = repository;
    }

    public long processOrder(Order order, Payment payment) {

        long amount = discounts.finalAmount(order);

        long collected = payment.pay(amount);

        repository.save(order);

        System.out.println(
            invoices.generateInvoice(order, amount, collected)
        );

        return collected;
    }

    public void sendNotification(Order order) {
        notifications.sendOrderConfirmation(order);
    }

    public Order findOrder(String id) {
        return repository.find(id);
    }
}