package com.dogwalking.controller;

import com.dogwalking.dto.Result;
import com.dogwalking.entity.Order;
import com.dogwalking.service.OrderService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    
    private final OrderService orderService;
    
    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }
    
    @GetMapping("/pending")
    public Result<List<Order>> getPendingOrders() {
        return Result.success(orderService.getAllPendingOrders());
    }
    
    @GetMapping("/my-published")
    public Result<List<Order>> getMyPublishedOrders(Authentication authentication) {
        Long userId = (Long) authentication.getPrincipal();
        return Result.success(orderService.getMyPublishedOrders(userId));
    }
    
    @GetMapping("/my-taken")
    public Result<List<Order>> getMyTakenOrders(Authentication authentication) {
        Long userId = (Long) authentication.getPrincipal();
        return Result.success(orderService.getMyTakenOrders(userId));
    }
    
    @GetMapping("/{id}")
    public Result<Order> getOrderById(@PathVariable Long id) {
        return Result.success(orderService.getOrderById(id));
    }
    
    @PostMapping
    public Result<Order> createOrder(Authentication authentication, @RequestBody Order order) {
        Long userId = (Long) authentication.getPrincipal();
        order.setPublisherId(userId);
        return Result.success(orderService.createOrder(order));
    }
    
    @PostMapping("/{id}/take")
    public Result<Order> takeOrder(Authentication authentication, @PathVariable Long id) {
        Long userId = (Long) authentication.getPrincipal();
        return Result.success(orderService.takeOrder(id, userId));
    }
    
    @PostMapping("/{id}/complete")
    public Result<Order> completeOrder(Authentication authentication, @PathVariable Long id) {
        Long userId = (Long) authentication.getPrincipal();
        return Result.success(orderService.completeOrder(id, userId));
    }
    
    @PostMapping("/{id}/cancel")
    public Result<Order> cancelOrder(Authentication authentication, @PathVariable Long id) {
        Long userId = (Long) authentication.getPrincipal();
        return Result.success(orderService.cancelOrder(id, userId));
    }
}