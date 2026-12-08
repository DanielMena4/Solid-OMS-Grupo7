public class PremiumDiscount implements DiscountPolicy {
    public String customerType() { return "PREMIUM"; }
    public int percentage() { return 10; }
}