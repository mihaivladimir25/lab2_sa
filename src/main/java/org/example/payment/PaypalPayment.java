package org.example.payment;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
class PaypalPayment implements PaymentStrategy {

    private static final Logger log = LoggerFactory.getLogger(PaypalPayment.class);

    @Override
    public void pay(double amount) {
        log.info("Paid {} using PayPal", amount);
    }

    @Override
    public String methodKey() {
        return "PAYPAL";
    }
}
