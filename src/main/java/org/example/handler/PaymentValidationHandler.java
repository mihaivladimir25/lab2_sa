package org.example.handler;

import org.example.Order;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class PaymentValidationHandler extends OrderValidationHandler {

    private static final Logger log = LoggerFactory.getLogger(PaymentValidationHandler.class);

    @Override
    protected boolean handleOrder(Order order) {
        log.info("Payment validation passed for order {}", order.getId());
        return true;
    }
}
