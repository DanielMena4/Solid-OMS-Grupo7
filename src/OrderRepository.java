public interface OrderRepository {
    // Contract: save stores the order by its id; find returns null if the id does not exist.
    void save(Order order);
    Order find(String id);
}