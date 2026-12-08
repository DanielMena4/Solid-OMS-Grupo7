import java.util.ArrayList;
import java.util.List;

public class ListOrderRepository implements OrderRepository {
    private final List<Order> orders = new ArrayList<>();

    public void save(Order order) {
        orders.removeIf(existing -> existing.getId().equals(order.getId()));
        orders.add(order);
    }

    public Order find(String id) {
        for (Order order : orders) {
            if (order.getId().equals(id)) {
                return order;
            }
        }
        return null;
    }
}