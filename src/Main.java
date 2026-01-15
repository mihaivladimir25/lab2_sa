public class Main {
    public static void main(String[] args) {
        OrderController controller = new OrderController();
        Order order = new Order();
        order.setProduct("Laptop");
        controller.placeOrder(order);
    }
}
