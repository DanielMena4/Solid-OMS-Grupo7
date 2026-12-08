public class NoDiscount implements DiscountPolicy {
    public String customerType() { return "OTHER"; }
    public int percentage() { return 0; }
}