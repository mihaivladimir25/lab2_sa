public class OrderController {
    private OrderService service = new OrderService();

    public void placeOrder(Order order) {
        service.placeOrder(order);
    }
}
