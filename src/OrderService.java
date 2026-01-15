public class OrderService {

    private OrderRepository repo = new OrderRepository();
    private PlaceOrderCommand command = new PlaceOrderCommand();
    private NotificationObserver notifier = new EmailNotification();

    public void placeOrder(Order order) {

        OrderHandler chain = new InventoryCheckHandler();
        chain.setNext(new PaymentValidationHandler());

        chain.handle(order);

        order.setStatus("PLACED");
        repo.save(order);

        command.execute(order);
        notifier.notifyUser("Order " + order.getId() + " placed");
    }
}
