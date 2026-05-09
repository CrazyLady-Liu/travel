package com.example.reimbursement.controller;

import com.example.reimbursement.dto.Result;
import com.example.reimbursement.entity.Order;
import com.example.reimbursement.service.OrderService;
import com.example.reimbursement.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/order")
public class OrderController {
    @Autowired
    private OrderService orderService;
    
    @Autowired
    private JwtUtil jwtUtil;

    @GetMapping("/pending")
    public Result<List<Order>> getPendingOrders() {
        return Result.success(orderService.getAllPendingOrders());
    }

    @GetMapping("/my-published")
    public Result<List<Order>> getMyPublishedOrders(@RequestHeader("Authorization") String authHeader) {
        String token = authHeader.replace("Bearer ", "");
        Long userId = jwtUtil.getUserIdFromToken(token);
        return Result.success(orderService.getMyPublishedOrders(userId));
    }

    @GetMapping("/my-taken")
    public Result<List<Order>> getMyTakenOrders(@RequestHeader("Authorization") String authHeader) {
        String token = authHeader.replace("Bearer ", "");
        Long userId = jwtUtil.getUserIdFromToken(token);
        return Result.success(orderService.getMyTakenOrders(userId));
    }

    @GetMapping("/{id}")
    public Result<Order> getOrderById(@PathVariable Long id) {
        return Result.success(orderService.getOrderById(id));
    }

    @PostMapping("/publish")
    public Result<Order> publishOrder(@RequestHeader("Authorization") String authHeader, @RequestBody Order order) {
        String token = authHeader.replace("Bearer ", "");
        Long userId = jwtUtil.getUserIdFromToken(token);
        order.setPublisherId(userId);
        return Result.success(orderService.publishOrder(order));
    }

    @PostMapping("/{id}/take")
    public Result<Order> takeOrder(@RequestHeader("Authorization") String authHeader, @PathVariable Long id) {
        String token = authHeader.replace("Bearer ", "");
        Long userId = jwtUtil.getUserIdFromToken(token);
        return Result.success(orderService.takeOrder(id, userId));
    }

    @PostMapping("/{id}/complete")
    public Result<Order> completeOrder(@RequestHeader("Authorization") String authHeader, @PathVariable Long id) {
        String token = authHeader.replace("Bearer ", "");
        Long userId = jwtUtil.getUserIdFromToken(token);
        return Result.success(orderService.completeOrder(id, userId));
    }

    @PostMapping("/{id}/cancel")
    public Result<Order> cancelOrder(@RequestHeader("Authorization") String authHeader, @PathVariable Long id) {
        String token = authHeader.replace("Bearer ", "");
        Long userId = jwtUtil.getUserIdFromToken(token);
        return Result.success(orderService.cancelOrder(id, userId));
    }
}
