public class PaymentValidationHandler extends OrderHandler {
    public void handle(Order order) {
        System.out.println("Payment validation OK");
        if (next != null) next.handle(order);
    }
}
