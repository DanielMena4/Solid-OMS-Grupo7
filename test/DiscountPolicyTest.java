public class DiscountPolicyTest {
    private static int passed;
    private static void check(String name, boolean condition) {
        if (!condition) throw new AssertionError(name);
        passed++;
        System.out.println("PASS: " + name);
    }
    public static void main(String[] args) {
        DiscountCalculator calculator = new DiscountCalculator();
        check("REGULAR 10000 -> 9500",
            calculator.finalAmount(new Order("D1", 10000, "REGULAR")) == 9500);
        check("PREMIUM 10000 -> 9000",
            calculator.finalAmount(new Order("D2", 10000, "PREMIUM")) == 9000);
        check("OTHER 10000 -> 10000",
            calculator.finalAmount(new Order("D3", 10000, "OTHER")) == 10000);
        check("VIP 10000 -> 8000",
            calculator.finalAmount(new Order("D4", 10000, "VIP")) == 8000);
        System.out.println("Passed: " + passed);
    }
}