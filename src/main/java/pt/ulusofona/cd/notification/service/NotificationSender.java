package pt.ulusofona.cd.notification.service;

import org.springframework.stereotype.Component;

@Component
public class NotificationSender {

    public void send(String recipient, String message) {
        System.out.println("Sending email to " + recipient + ": " + message);
    }
}
