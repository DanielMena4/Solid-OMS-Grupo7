public class NotificationScenarioTest {
    private static int passed;
    private static void check(String name, boolean condition) {
        if (!condition) throw new AssertionError(name);
        passed++;
        System.out.println("PASS: " + name);
    }
    public static void main(String[] args) {
        OrderService service = new OrderService(new MemoryOrderRepository());

        Order a01 = new Order("A01", 10000, "REGULAR");
        check("A01 REGULAR immediate payment",
            service.processOrder(a01, new CreditCardPayment()) == 9500);
        service.sendNotification(a01);

        Order a02 = new Order("A02", 20000, "PREMIUM");
        check("A02 PREMIUM deferred payment",
            service.processOrder(a02, new DeferredPayment()) == 0);
        service.sendNotification(a02);

        Order a03 = new Order("A03", 10000, "VIP");
        check("A03 VIP immediate payment",
            service.processOrder(a03, new CreditCardPayment()) == 8000);
        service.sendNotification(a03);

        System.out.println("Passed: " + passed);
    }
}