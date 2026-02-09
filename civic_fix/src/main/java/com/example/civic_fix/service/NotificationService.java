package com.example.civic_fix.service;

import java.util.List;
import com.example.civic_fix.Entity.Notification;

public interface NotificationService {

    Notification createNotification(Notification notification);

    List<Notification> getNotificationsByUser(Long userId);

    List<Notification> getUnreadNotifications(Long userId);

    Notification markAsRead(Long notificationId);
}
