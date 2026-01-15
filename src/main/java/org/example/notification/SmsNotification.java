package org.example.notification;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class SmsNotification implements Observer {

    private static final Logger log = LoggerFactory.getLogger(SmsNotification.class);

    @Override
    public void update(String message) {
        log.info("SMS sent: {}", message);
    }
}
