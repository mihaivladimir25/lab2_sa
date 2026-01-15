package org.example.command;

import org.example.Order;
import org.example.model.OrderStatus;
import org.example.notification.NotificationService;
import org.example.payment.PaymentStrategy;
import org.example.repository.OrderRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class PlaceOrderCommand implements OrderCommand {

    private static final Logger log = LoggerFactory.getLogger(PlaceOrderCommand.class);

    private final Order order;
    private final PaymentStrategy strategy;
    private final OrderRepository orderRepository;
    private final NotificationService notificationService;

    public PlaceOrderCommand(Order order,
                             PaymentStrategy strategy,
                             OrderRepository orderRepository,
                             NotificationService notificationService) {
        this.order = order;
        this.strategy = strategy;
        this.orderRepository = orderRepository;
        this.notificationService = notificationService;
    }

    @Override
    public void execute() {
        log.info("Placing order for {}", order.getCustomerName());
        strategy.pay(order.getTotalAmount());
        order.updateStatus(OrderStatus.PLACED);
        orderRepository.save(order);
        notificationService.notifyObservers("Order #" + order.getId() + " placed");
    }
}
