package org.example.service;

import lombok.extern.slf4j.Slf4j;
import org.example.command.CancelOrderCommand;
import org.example.command.PlaceOrderCommand;
import org.example.handler.OrderValidationHandler;
import org.example.Order;
import org.example.model.OrderStatus;
import org.example.notification.NotificationService;
import org.example.payment.PaymentStrategyResolver;
import org.example.repository.OrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderValidationHandler validationChain;
    private final PaymentStrategyResolver paymentResolver;
    private final NotificationService notificationService;

    public OrderService(OrderRepository orderRepository,
                        OrderValidationHandler validationChain,
                        PaymentStrategyResolver paymentResolver,
                        NotificationService notificationService) {
        this.orderRepository = orderRepository;
        this.validationChain = validationChain;
        this.paymentResolver = paymentResolver;
        this.notificationService = notificationService;
    }

    public List<Order> findAll() {
        return orderRepository.findAll();
    }

    public Order findById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Order not found: " + id));
    }

    @Transactional
    public Order createAndPlace(Order order) {
        validationChain.validate(order);

        var strategy = paymentResolver.resolve(order.getPaymentMethod());
        var cmd = new PlaceOrderCommand(order, strategy, orderRepository, notificationService);
        cmd.execute();

        return findById(order.getId());
    }

    @Transactional
    public Order cancel(Long id) {
        Order order = findById(id);
        if (order.getStatus() == OrderStatus.CANCELLED) {
            return order;
        }
        var cmd = new CancelOrderCommand(order, orderRepository, notificationService);
        cmd.execute();
        return order;
    }

    @Transactional
    public Order updateStatus(Long id, OrderStatus status) {
        Order order = findById(id);
        order.updateStatus(status);
        Order saved = orderRepository.save(order);
        notificationService.notifyObservers("Order #" + saved.getId() + " status changed to " + saved.getStatus());
        return saved;
    }
}
