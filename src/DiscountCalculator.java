import java.util.HashMap;
import java.util.Map;

public class DiscountCalculator {
    private final Map<String, DiscountPolicy> policies = new HashMap<>();
    private final DiscountPolicy defaultPolicy = new NoDiscount();

    public DiscountCalculator() {
        for (DiscountPolicy policy : DiscountPolicies.defaults()) {
            register(policy);
        }
    }

    public void register(DiscountPolicy policy) {
        policies.put(policy.customerType(), policy);
    }

    public long finalAmount(Order order) {
        DiscountPolicy policy =
            policies.getOrDefault(order.getCustomerType(), defaultPolicy);
        long total = order.getTotalCents();
        return total - total * policy.percentage() / 100;
    }
}