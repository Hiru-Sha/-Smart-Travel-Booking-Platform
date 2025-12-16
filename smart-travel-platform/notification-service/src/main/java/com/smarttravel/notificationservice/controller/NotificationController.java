package com.smarttravel.notificationservice.controller;

import org.springframework.web.bind.annotation.*;
import com.smarttravel.notificationservice.dto.NotificationRequest;
import com.smarttravel.notificationservice.service.NotificationService;

@RestController
@RequestMapping("/notifications")
public class NotificationController {

    private final NotificationService service;

    public NotificationController(NotificationService service) {
        this.service = service;
    }

    @PostMapping
    public String notifyUser(@RequestBody NotificationRequest request) {
        return service.sendNotification(request);
    }
}
