import java.util.ArrayList;
import java.util.List;

public class OrderRepository {
    private final List<Order> db = new ArrayList<>();

    public void save(Order order) {
        db.add(order);
        System.out.println("Order saved");
    }
}
