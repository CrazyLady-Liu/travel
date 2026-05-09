package com.dogwalking.service;

import com.dogwalking.entity.Notification;
import com.dogwalking.entity.Order;
import com.dogwalking.mapper.NotificationMapper;
import com.dogwalking.mapper.OrderMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class OrderService {
    
    private final OrderMapper orderMapper;
    private final NotificationMapper notificationMapper;
    
    public OrderService(OrderMapper orderMapper, NotificationMapper notificationMapper) {
        this.orderMapper = orderMapper;
        this.notificationMapper = notificationMapper;
    }
    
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
    
    public Order createOrder(Order order) {
        orderMapper.insert(order);
        return orderMapper.findById(order.getId());
    }
    
    @Transactional
    public Order takeOrder(Long orderId, Long takerId) {
        int updated = orderMapper.takeOrder(orderId, takerId);
        if (updated == 0) {
            throw new RuntimeException("接单失败，订单可能已被接单或不存在");
        }
        
        Order order = orderMapper.findById(orderId);
        
        // 发送通知给发布者
        Notification notification = new Notification();
        notification.setUserId(order.getPublisherId());
        notification.setType("ORDER_TAKEN");
        notification.setTitle("您的订单被接单了！");
        notification.setContent("您的订单 \"" + order.getTitle() + "\" 已被接单，服务即将开始！");
        notification.setRelatedOrderId(orderId);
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
            notification.setType("ORDER_COMPLETED");
            notification.setTitle("订单已完成！");
            notification.setContent("您承接的订单 \"" + order.getTitle() + "\" 已被发布者确认完成！");
            notification.setRelatedOrderId(orderId);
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
            notification.setType("ORDER_CANCELLED");
            notification.setTitle("订单已取消");
            notification.setContent("您承接的订单 \"" + order.getTitle() + "\" 已被发布者取消");
            notification.setRelatedOrderId(orderId);
            notificationMapper.insert(notification);
        }
        
        return orderMapper.findById(orderId);
    }
}