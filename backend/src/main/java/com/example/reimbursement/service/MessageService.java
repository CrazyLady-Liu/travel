package com.example.reimbursement.service;

import com.example.reimbursement.entity.Message;
import com.example.reimbursement.mapper.MessageMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MessageService {
    @Autowired
    private MessageMapper messageMapper;

    public List<Message> getUserMessages(Long userId) {
        return messageMapper.selectByUserId(userId);
    }

    public void markAsRead(Long messageId) {
        messageMapper.markAsRead(messageId);
    }

    public int getUnreadCount(Long userId) {
        return messageMapper.countUnread(userId);
    }
}
