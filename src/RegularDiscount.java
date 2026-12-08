public class RegularDiscount implements DiscountPolicy {
    public String customerType() { return "REGULAR"; }
    public int percentage() { return 5; }
}