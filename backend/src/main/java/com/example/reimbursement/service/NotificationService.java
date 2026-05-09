package com.example.reimbursement.service;

import com.example.reimbursement.entity.Notification;
import com.example.reimbursement.mapper.NotificationMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NotificationService {
    @Autowired
    private NotificationMapper notificationMapper;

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
