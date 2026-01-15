public class PlaceOrderCommand implements OrderCommand {
    private PaymentStrategy payment = new CreditCardPayment();

    public void execute(Order order) {
        payment.pay(order);
    }
}
