public class VipDiscount implements DiscountPolicy {
    public String customerType() { return "VIP"; }
    public int percentage() { return 20; }
}