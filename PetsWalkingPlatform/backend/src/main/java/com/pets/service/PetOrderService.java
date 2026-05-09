package com.pets.service;

import com.pets.entity.PetOrder;
import com.pets.mapper.PetOrderMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class PetOrderService {

    private final PetOrderMapper orderMapper;

    public PetOrderService(PetOrderMapper orderMapper) {
        this.orderMapper = orderMapper;
    }

    public List<PetOrder> getAllPending() {
        return orderMapper.findAllPending();
    }

    public List<PetOrder> getMyPublished(Long userId) {
        return orderMapper.findByPublisherId(userId);
    }

    public List<PetOrder> getMyTaken(Long userId) {
        return orderMapper.findByTakerId(userId);
    }

    public PetOrder createOrder(PetOrder order) {
        orderMapper.insert(order);
        return orderMapper.findById(order.getId());
    }

    @Transactional
    public PetOrder takeOrder(Long orderId, Long takerId) {
        int updated = orderMapper.takeOrder(orderId, takerId);
        if (updated == 0) {
            throw new RuntimeException("接单失败");
        }
        return orderMapper.findById(orderId);
    }

    public PetOrder completeOrder(Long orderId, Long userId) {
        PetOrder order = orderMapper.findById(orderId);
        if (order == null || !order.getPublisherId().equals(userId)) {
            throw new RuntimeException("无权限");
        }
        orderMapper.completeOrder(orderId);
        return orderMapper.findById(orderId);
    }

    public PetOrder cancelOrder(Long orderId, Long userId) {
        PetOrder order = orderMapper.findById(orderId);
        if (order == null || !order.getPublisherId().equals(userId)) {
            throw new RuntimeException("无权限");
        }
        if ("COMPLETED".equals(order.getOrderStatus()) || "CANCELLED".equals(order.getOrderStatus())) {
            throw new RuntimeException("订单已完成或取消");
        }
        orderMapper.cancelOrder(orderId);
        return orderMapper.findById(orderId);
    }
}
