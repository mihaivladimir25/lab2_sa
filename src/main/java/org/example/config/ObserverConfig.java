package org.example.config;

import jakarta.annotation.PostConstruct;
import org.example.notification.EmailNotification;
import org.example.notification.NotificationService;
import org.example.notification.SmsNotification;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ObserverConfig {

    private final NotificationService notificationService;
    private final EmailNotification emailNotification;
    private final SmsNotification smsNotification;

    public ObserverConfig(NotificationService notificationService,
                          EmailNotification emailNotification,
                          SmsNotification smsNotification) {
        this.notificationService = notificationService;
        this.emailNotification = emailNotification;
        this.smsNotification = smsNotification;
    }

    @PostConstruct
    public void registerObservers() {
        notificationService.addObserver(emailNotification);
        notificationService.addObserver(smsNotification);
    }
}
