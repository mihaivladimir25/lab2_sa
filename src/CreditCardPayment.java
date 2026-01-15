public class CreditCardPayment implements PaymentStrategy {
    public void pay(Order order) {
        System.out.println("Payment processed for order " + order.getId());
    }
}
