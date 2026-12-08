import java.util.Arrays;
import java.util.List;

public class DiscountPolicies {
    public static List<DiscountPolicy> defaults() {
        return Arrays.asList(
            new RegularDiscount(),
            new PremiumDiscount(),
            new VipDiscount()
        );
    }
}