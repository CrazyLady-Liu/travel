package com.example.reimbursement.controller;

import com.example.reimbursement.dto.Result;
import com.example.reimbursement.entity.ToyOrder;
import com.example.reimbursement.service.ToyOrderService;
import com.example.reimbursement.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = "*")
public class ToyOrderController {
    @Autowired
    private ToyOrderService toyOrderService;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping
    public Result<ToyOrder> createOrder(@RequestHeader("Authorization") String authHeader, @RequestBody Map<String, Object> request) {
        try {
            Long userId = getUserIdFromToken(authHeader);
            ToyOrder order = toyOrderService.createOrder(
                userId,
                (String) request.get("toyName"),
                (String) request.get("toyType"),
                (String) request.get("toyCondition"),
                (Integer) request.get("toyAge"),
                (Integer) request.getOrDefault("quantity", 1),
                (String) request.get("description"),
                (String) request.get("pickupAddress"),
                request.get("pickupTime") != null ? LocalDateTime.parse((String) request.get("pickupTime")) : null,
                (String) request.get("contactName"),
                (String) request.get("contactPhone")
            );
            return Result.success(order);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @GetMapping
    public Result<List<ToyOrder>> getUserOrders(@RequestHeader("Authorization") String authHeader) {
        try {
            Long userId = getUserIdFromToken(authHeader);
            return Result.success(toyOrderService.getUserOrders(userId));
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @GetMapping("/{id}")
    public Result<ToyOrder> getOrderById(@PathVariable Long id) {
        try {
            return Result.success(toyOrderService.getOrderById(id));
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @PostMapping("/{id}/cancel")
    public Result<Void> cancelOrder(@RequestHeader("Authorization") String authHeader, @PathVariable Long id) {
        try {
            toyOrderService.cancelOrder(id);
            return Result.success(null);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @GetMapping("/admin/all")
    public Result<List<ToyOrder>> getAllOrders() {
        try {
            return Result.success(toyOrderService.getAllOrders());
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @PostMapping("/admin/{id}/price")
    public Result<Void> updateOrderPrice(@PathVariable Long id, @RequestBody Map<String, Object> request) {
        try {
            BigDecimal finalPrice = new BigDecimal(request.get("finalPrice").toString());
            toyOrderService.updateOrderPrice(id, finalPrice);
            return Result.success(null);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @PostMapping("/admin/{id}/pickup")
    public Result<Void> schedulePickup(@PathVariable Long id, @RequestBody Map<String, Object> request) {
        try {
            toyOrderService.schedulePickup(
                id,
                (String) request.get("pickupAddress"),
                LocalDateTime.parse((String) request.get("pickupTime"))
            );
            return Result.success(null);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @PostMapping("/admin/{id}/picked-up")
    public Result<Void> markAsPickedUp(@PathVariable Long id) {
        try {
            toyOrderService.markAsPickedUp(id);
            return Result.success(null);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @PostMapping("/admin/{id}/complete")
    public Result<Void> completeOrder(@PathVariable Long id) {
        try {
            toyOrderService.completeOrder(id);
            return Result.success(null);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    private Long getUserIdFromToken(String authHeader) {
        String token = authHeader.replace("Bearer ", "");
        return jwtUtil.getUserIdFromToken(token);
    }
}
