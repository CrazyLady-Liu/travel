package com.pets.controller;

import com.pets.dto.Result;
import com.pets.entity.PetOrder;
import com.pets.service.PetOrderService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class PetOrderController {

    private final PetOrderService orderService;

    public PetOrderController(PetOrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping("/pending")
    public Result<List<PetOrder>> getPendingOrders() {
        return Result.success(orderService.getAllPending());
    }

    @GetMapping("/my-published")
    public Result<List<PetOrder>> getMyPublished(Authentication auth) {
        Long userId = (Long) auth.getPrincipal();
        return Result.success(orderService.getMyPublished(userId));
    }

    @GetMapping("/my-taken")
    public Result<List<PetOrder>> getMyTaken(Authentication auth) {
        Long userId = (Long) auth.getPrincipal();
        return Result.success(orderService.getMyTaken(userId));
    }

    @PostMapping
    public Result<PetOrder> createOrder(Authentication auth, @RequestBody PetOrder order) {
        Long userId = (Long) auth.getPrincipal();
        order.setPublisherId(userId);
        return Result.success(orderService.createOrder(order));
    }

    @PostMapping("/{id}/take")
    public Result<PetOrder> takeOrder(Authentication auth, @PathVariable Long id) {
        Long userId = (Long) auth.getPrincipal();
        return Result.success(orderService.takeOrder(id, userId));
    }

    @PostMapping("/{id}/complete")
    public Result<PetOrder> completeOrder(Authentication auth, @PathVariable Long id) {
        Long userId = (Long) auth.getPrincipal();
        return Result.success(orderService.completeOrder(id, userId));
    }

    @PostMapping("/{id}/cancel")
    public Result<PetOrder> cancelOrder(Authentication auth, @PathVariable Long id) {
        Long userId = (Long) auth.getPrincipal();
        return Result.success(orderService.cancelOrder(id, userId));
    }
}
