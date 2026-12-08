import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class OrderManagementTest {

    private static int passed;

    private static void check(String name, boolean condition) {
        if (!condition) throw new AssertionError(name);

        passed++;
        System.out.println("PASS: " + name);
    }

    public static void main(String[] args) {

        // Original regression tests

        DiscountCalculator calculator = new DiscountCalculator();

        Order regular = new Order("T1", 10000, "REGULAR");
        Order premium = new Order("T2", 20000, "PREMIUM");

        check("Regular discount",
            calculator.finalAmount(regular) == 9500);

        check("Premium discount",
            calculator.finalAmount(premium) == 18000);

        check("No discount",
            calculator.finalAmount(
                new Order("T3", 10000, "OTHER")
            ) == 10000);

        OrderService service = new OrderService(new MemoryOrderRepository());

        check("Immediate payment",
            service.processOrder(
                regular, new CreditCardPayment()
            ) == 9500);

        check("Deferred payment",
            service.processOrder(
                premium, new DeferredPayment()
            ) == 0);

        check("Stored regular order",
            service.findOrder("T1") == regular);

        check("Stored deferred order",
            service.findOrder("T2") == premium);

        check("Unknown order",
            service.findOrder("missing") == null);


        // LSP tests

        System.out.println("\n--- LSP TESTS ---");

        verifyPayment(
            service,
            new Order("LSP1", 10000, "OTHER"),
            "LSP1",
            new CreditCardPayment(),
            10000
        );

        verifyPayment(
            service,
            new Order("LSP2", 10000, "OTHER"),
            "LSP2",
            new DeferredPayment(),
            0
        );
        // VIP discount tests

System.out.println("\n--- VIP TESTS ---");

Order vipImmediate = new Order("VIP1", 10000, "VIP");
Order vipDeferred = new Order("VIP2", 10000, "VIP");

check("VIP discount",
    calculator.finalAmount(vipImmediate) == 8000);

check("VIP immediate payment",
    service.processOrder(
        vipImmediate, new CreditCardPayment()
    ) == 8000);

check("VIP deferred payment",
    service.processOrder(
        vipDeferred, new DeferredPayment()
    ) == 0);

check("Stored VIP immediate order",
    service.findOrder("VIP1") == vipImmediate);

check("Stored VIP deferred order",
    service.findOrder("VIP2") == vipDeferred);
        System.out.println("\nPassed: " + passed);
    }

    private static void verifyPayment(
        OrderService service,
        Order order,
        String id,
        Payment payment,
        long expectedCollected
    ) {

        ByteArrayOutputStream output =
            new ByteArrayOutputStream();

        PrintStream originalOut = System.out;

        long collected;

        try {
            System.setOut(new PrintStream(output));

            collected = service.processOrder(order, payment);

            service.sendNotification(order);

        } finally {
            System.setOut(originalOut);
        }

        String result = output.toString();

        System.out.print(result);

        check("LSP collected amount " + id,
            collected == expectedCollected);

        check("LSP stored order " + id,
            service.findOrder(id) == order);

        check("LSP invoice " + id,
            result.contains(
                "INVOICE " + id +
                " | total cents=10000" +
                " | collected cents=" + expectedCollected
            ));

        check("LSP notification " + id,
            result.contains("EMAIL: Order confirmed: " + id));
    }
}