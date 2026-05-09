package com.example.reimbursement.service;

import com.example.reimbursement.entity.Order;
import com.example.reimbursement.mapper.OrderMapper;
import com.example.reimbursement.mapper.NotificationMapper;
import com.example.reimbursement.entity.Notification;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class OrderService {
    @Autowired
    private OrderMapper orderMapper;

    @Autowired
    private NotificationMapper notificationMapper;

    public List<Order> getAllPendingOrders() {
        return orderMapper.findAllPending();
    }

    public List<Order> getMyPublishedOrders(Long userId) {
        return orderMapper.findByPublisherId(userId);
    }

    public List<Order> getMyTakenOrders(Long userId) {
        return orderMapper.findByTakerId(userId);
    }

    public Order getOrderById(Long id) {
        return orderMapper.findById(id);
    }

    public Order publishOrder(Order order) {
        order.setStatus("PENDING");
        orderMapper.insert(order);
        return order;
    }

    @Transactional
    public Order takeOrder(Long orderId, Long takerId) {
        int updated = orderMapper.takeOrder(orderId, takerId);
        if (updated == 0) {
            throw new RuntimeException("接单失败，订单可能已被接单");
        }
        
        Order order = orderMapper.findById(orderId);
        
        // 发送通知给发布者
        Notification notification = new Notification();
        notification.setUserId(order.getPublisherId());
        notification.setTitle("您的订单被接单了");
        notification.setContent("您的宠物" + order.getPetName() + "的遛宠订单已被接单，请等待服务");
        notification.setType("ORDER_TAKEN");
        notificationMapper.insert(notification);
        
        return order;
    }

    @Transactional
    public Order completeOrder(Long orderId, Long userId) {
        Order order = orderMapper.findById(orderId);
        if (order == null) {
            throw new RuntimeException("订单不存在");
        }
        if (!order.getPublisherId().equals(userId)) {
            throw new RuntimeException("只有发布者可以完成订单");
        }
        
        orderMapper.completeOrder(orderId);
        
        // 发送通知给接单者
        if (order.getTakerId() != null) {
            Notification notification = new Notification();
            notification.setUserId(order.getTakerId());
            notification.setTitle("订单已完成");
            notification.setContent("您接的宠物" + order.getPetName() + "的遛宠订单已完成");
            notification.setType("ORDER_COMPLETED");
            notificationMapper.insert(notification);
        }
        
        return orderMapper.findById(orderId);
    }

    @Transactional
    public Order cancelOrder(Long orderId, Long userId) {
        Order order = orderMapper.findById(orderId);
        if (order == null) {
            throw new RuntimeException("订单不存在");
        }
        if (!order.getPublisherId().equals(userId)) {
            throw new RuntimeException("只有发布者可以取消订单");
        }
        if ("COMPLETED".equals(order.getStatus()) || "CANCELLED".equals(order.getStatus())) {
            throw new RuntimeException("订单已完成或已取消，无法取消");
        }
        
        orderMapper.cancelOrder(orderId);
        
        // 发送通知给接单者
        if (order.getTakerId() != null) {
            Notification notification = new Notification();
            notification.setUserId(order.getTakerId());
            notification.setTitle("订单已取消");
            notification.setContent("您接的宠物" + order.getPetName() + "的遛宠订单已被发布者取消");
            notification.setType("ORDER_CANCELLED");
            notificationMapper.insert(notification);
        }
        
        return orderMapper.findById(orderId);
    }
}
