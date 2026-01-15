package org.example.payment;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class CreditCardPayment implements PaymentStrategy {

    private static final Logger log = LoggerFactory.getLogger(CreditCardPayment.class);

    @Override
    public void pay(double amount) {
        log.info("Paid {} using Credit Card", amount);
    }

    @Override
    public String methodKey() {
        return "CREDIT_CARD";
    }
}
