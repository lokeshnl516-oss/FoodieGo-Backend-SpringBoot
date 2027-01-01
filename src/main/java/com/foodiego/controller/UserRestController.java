package com.foodiego.controller;

import com.foodiego.dto.*;
import com.foodiego.entity.Order;
import com.foodiego.entity.OrderItem;
import com.foodiego.service.FoodItemService;
import com.foodiego.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/user")
@CrossOrigin(origins = "*")
public class UserRestController {

    @Autowired
    private FoodItemService foodItemService;

    @Autowired
    private OrderService orderService;

    @GetMapping("/profile")
    public ResponseEntity<ApiResponse<String>> getProfile() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        return ResponseEntity.ok(ApiResponse.success("User profile", email));
    }

    @GetMapping("/orders")
    public ResponseEntity<ApiResponse<List<OrderResponse>>> getUserOrders() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        List<Order> orders = orderService.getUserOrders(email);
        List<OrderResponse> responses = orders.stream().map(this::convertToOrderResponse).collect(Collectors.toList());
        return ResponseEntity.ok(ApiResponse.success("Orders retrieved", responses));
    }

    @GetMapping("/orders/{orderId}")
    public ResponseEntity<ApiResponse<OrderResponse>> getOrderById(@PathVariable Integer orderId) {
        Order order = orderService.getOrderById(orderId);
        if (order != null) {
            return ResponseEntity.ok(ApiResponse.success("Order found", convertToOrderResponse(order)));
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
            .body(ApiResponse.error(404, "Order not found"));
    }

    @PostMapping("/orders")
    public ResponseEntity<ApiResponse<OrderResponse>> createOrder(@RequestBody OrderRequest request) {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        try {
            Order order = orderService.createOrder(email, request.getItems());
            return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Order created successfully", convertToOrderResponse(order)));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(ApiResponse.error(400, e.getMessage()));
        }
    }

    private OrderResponse convertToOrderResponse(Order order) {
        List<OrderResponse.OrderItemResponse> items = order.getOrderItems().stream()
            .map(oi -> new OrderResponse.OrderItemResponse(
                oi.getFoodItem().getItemId(),
                oi.getFoodItem().getName(),
                oi.getQuantity(),
                oi.getPrice()
            ))
            .collect(Collectors.toList());

        return new OrderResponse(
            order.getOrderId(),
            order.getUser().getUserId(),
            order.getTotalAmount(),
            order.getStatus().name(),
            order.getCreatedAt(),
            order.getUpdatedAt(),
            items
        );
    }
}
