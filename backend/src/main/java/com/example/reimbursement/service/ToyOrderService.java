package com.example.reimbursement.service;

import com.example.reimbursement.entity.Message;
import com.example.reimbursement.entity.ToyOrder;
import com.example.reimbursement.mapper.MessageMapper;
import com.example.reimbursement.mapper.ToyOrderMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.UUID;

@Service
public class ToyOrderService {
    @Autowired
    private ToyOrderMapper toyOrderMapper;

    @Autowired
    private MessageMapper messageMapper;

    public ToyOrder createOrder(Long userId, String toyName, String toyType, String toyCondition, Integer toyAge,
                                Integer quantity, String description, String pickupAddress, LocalDateTime pickupTime,
                                String contactName, String contactPhone) {
        BigDecimal estimatedPrice = calculateEstimatedPrice(toyType, toyCondition, toyAge, quantity);

        ToyOrder order = new ToyOrder();
        order.setUserId(userId);
        order.setOrderNo("TOY" + System.currentTimeMillis());
        order.setToyName(toyName);
        order.setToyType(toyType);
        order.setToyCondition(toyCondition);
        order.setToyAge(toyAge);
        order.setQuantity(quantity);
        order.setDescription(description);
        order.setEstimatedPrice(estimatedPrice);
        order.setStatus("PENDING");
        order.setPickupAddress(pickupAddress);
        order.setPickupTime(pickupTime);
        order.setContactName(contactName);
        order.setContactPhone(contactPhone);

        toyOrderMapper.insert(order);

        sendMessage(userId, "订单创建成功", "您的订单 " + order.getOrderNo() + " 已创建成功，预估价格：" + estimatedPrice + "元");

        return order;
    }

    private BigDecimal calculateEstimatedPrice(String toyType, String toyCondition, Integer toyAge, Integer quantity) {
        BigDecimal basePrice = switch (toyType) {
            case "PLUSH_BEAR" -> BigDecimal.valueOf(50);
            case "PLUSH_RABBIT" -> BigDecimal.valueOf(40);
            case "PLUSH_CAT" -> BigDecimal.valueOf(45);
            case "PLUSH_DOG" -> BigDecimal.valueOf(55);
            case "PLUSH_OTHER" -> BigDecimal.valueOf(30);
            default -> BigDecimal.valueOf(35);
        };

        BigDecimal conditionMultiplier = switch (toyCondition) {
            case "NEW" -> BigDecimal.valueOf(1.0);
            case "LIKE_NEW" -> BigDecimal.valueOf(0.8);
            case "GOOD" -> BigDecimal.valueOf(0.6);
            case "FAIR" -> BigDecimal.valueOf(0.4);
            default -> BigDecimal.valueOf(0.3);
        };

        BigDecimal ageMultiplier = BigDecimal.valueOf(Math.max(0.1, 1.0 - (toyAge * 0.05)));

        return basePrice.multiply(conditionMultiplier).multiply(ageMultiplier).multiply(BigDecimal.valueOf(quantity))
                .setScale(2, java.math.RoundingMode.HALF_UP);
    }

    public List<ToyOrder> getUserOrders(Long userId) {
        return toyOrderMapper.selectByUserId(userId);
    }

    public List<ToyOrder> getAllOrders() {
        return toyOrderMapper.selectAll();
    }

    public ToyOrder getOrderById(Long id) {
        return toyOrderMapper.selectById(id);
    }

    public void updateOrderPrice(Long orderId, BigDecimal finalPrice) {
        ToyOrder order = toyOrderMapper.selectById(orderId);
        if (order == null) {
            throw new RuntimeException("订单不存在");
        }
        toyOrderMapper.updateStatusAndPrice(orderId, "PRICED", finalPrice);
        sendMessage(order.getUserId(), "订单已估价", "您的订单 " + order.getOrderNo() + " 已完成估价，最终价格：" + finalPrice + "元");
    }

    public void schedulePickup(Long orderId, String pickupAddress, LocalDateTime pickupTime) {
        ToyOrder order = toyOrderMapper.selectById(orderId);
        if (order == null) {
            throw new RuntimeException("订单不存在");
        }
        toyOrderMapper.updatePickup(orderId, "PICKUP_SCHEDULED", pickupAddress, pickupTime);
        sendMessage(order.getUserId(), "上门取件已预约", "您的订单 " + order.getOrderNo() + " 取件时间：" + 
                    pickupTime.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")) + "，地址：" + pickupAddress);
    }

    public void markAsPickedUp(Long orderId) {
        ToyOrder order = toyOrderMapper.selectById(orderId);
        if (order == null) {
            throw new RuntimeException("订单不存在");
        }
        toyOrderMapper.updateStatus(orderId, "PICKED_UP");
        sendMessage(order.getUserId(), "玩具已取件", "您的订单 " + order.getOrderNo() + " 玩具已成功取件");
    }

    public void completeOrder(Long orderId) {
        ToyOrder order = toyOrderMapper.selectById(orderId);
        if (order == null) {
            throw new RuntimeException("订单不存在");
        }
        toyOrderMapper.updateStatus(orderId, "COMPLETED");
        sendMessage(order.getUserId(), "订单已完成", "您的订单 " + order.getOrderNo() + " 已完成，感谢您的支持！");
    }

    public void cancelOrder(Long orderId) {
        ToyOrder order = toyOrderMapper.selectById(orderId);
        if (order == null) {
            throw new RuntimeException("订单不存在");
        }
        toyOrderMapper.updateStatus(orderId, "CANCELLED");
        sendMessage(order.getUserId(), "订单已取消", "您的订单 " + order.getOrderNo() + " 已取消");
    }

    private void sendMessage(Long userId, String title, String content) {
        Message message = new Message();
        message.setUserId(userId);
        message.setTitle(title);
        message.setContent(content);
        message.setIsRead(false);
        messageMapper.insert(message);
    }
}
