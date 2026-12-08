public class RepositorySubstitutionTest {
    private static int passed;
    private static void check(String name, boolean condition) {
        if (!condition) throw new AssertionError(name);
        passed++;
        System.out.println("PASS: " + name);
    }
    public static void main(String[] args) {
        verify("Memory", new MemoryOrderRepository());
        verify("List", new ListOrderRepository());
        System.out.println("Passed: " + passed);
    }
    private static void verify(String name, OrderRepository repository) {
        OrderService service = new OrderService(repository);
        Order order = new Order("R1", 10000, "REGULAR");
        check(name + " repository processes order",
            service.processOrder(order, new CreditCardPayment()) == 9500);
        check(name + " repository stores and finds order",
            service.findOrder("R1") == order);
        check(name + " repository unknown order",
            service.findOrder("missing") == null);
    }
}