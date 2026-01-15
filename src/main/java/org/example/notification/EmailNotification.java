package org.example.notification;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class EmailNotification implements Observer {

    private static final Logger log = LoggerFactory.getLogger(EmailNotification.class);

    @Override
    public void update(String message) {
        log.info("EMAIL sent: {}", message);
    }
}
