package org.example.command;

import org.example.Order;
import org.example.model.OrderStatus;
import org.example.notification.NotificationService;
import org.example.repository.OrderRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CancelOrderCommand implements OrderCommand {

    private static final Logger log = LoggerFactory.getLogger(CancelOrderCommand.class);

    private final Order order;
    private final OrderRepository orderRepository;
    private final NotificationService notificationService;

    public CancelOrderCommand(Order order,
                              OrderRepository orderRepository,
                              NotificationService notificationService) {
        this.order = order;
        this.orderRepository = orderRepository;
        this.notificationService = notificationService;
    }

    @Override
    public void execute() {
        log.info("Cancelling order {}", order.getId());
        order.updateStatus(OrderStatus.CANCELLED);
        orderRepository.save(order);
        notificationService.notifyObservers("Order #" + order.getId() + " cancelled");
    }
}
