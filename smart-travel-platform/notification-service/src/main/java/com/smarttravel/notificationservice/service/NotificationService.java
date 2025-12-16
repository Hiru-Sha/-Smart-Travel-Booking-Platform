package com.smarttravel.notificationservice.service;

import org.springframework.stereotype.Service;
import com.smarttravel.notificationservice.dto.NotificationRequest;

@Service
public class NotificationService {

    public String sendNotification(NotificationRequest request) {
        return "Notification sent to user " + request.getUserId()
                + " : " + request.getMessage();
    }
}
