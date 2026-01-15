package org.example.notification;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class NotificationService {

    private static final Logger log = LoggerFactory.getLogger(NotificationService.class);

    private final List<Observer> observers = new ArrayList<>();

    public void addObserver(Observer o){
        observers.add(o);
        log.info("Observer registered: {}", o.getClass().getSimpleName());
    }

    public void notifyObservers(String msg){
        observers.forEach(o -> o.update(msg));
    }
}
