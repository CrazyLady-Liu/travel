package com.dogwalking.service;

import com.dogwalking.entity.Notification;
import com.dogwalking.mapper.NotificationMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NotificationService {
    
    private final NotificationMapper notificationMapper;
    
    public NotificationService(NotificationMapper notificationMapper) {
        this.notificationMapper = notificationMapper;
    }
    
    public List<Notification> getMyNotifications(Long userId) {
        return notificationMapper.findByUserId(userId);
    }
    
    public int getUnreadCount(Long userId) {
        return notificationMapper.countUnread(userId);
    }
    
    public void markAsRead(Long notificationId) {
        notificationMapper.markAsRead(notificationId);
    }
    
    public void markAllAsRead(Long userId) {
        notificationMapper.markAllAsRead(userId);
    }
}