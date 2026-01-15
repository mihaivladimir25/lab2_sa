package org.example.payment;

import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Component
public class PaymentStrategyResolver {

    private final Map<String, PaymentStrategy> byKey;

    public PaymentStrategyResolver(List<PaymentStrategy> strategies) {
        this.byKey = strategies.stream()
                .collect(Collectors.toUnmodifiableMap(PaymentStrategy::methodKey, Function.identity()));
    }

    public PaymentStrategy resolve(String methodKey) {
        PaymentStrategy strategy = byKey.get(methodKey);
        if (strategy == null) {
            throw new IllegalArgumentException("Unsupported payment method: " + methodKey + ". Supported: " + byKey.keySet());
        }
        return strategy;
    }
}
