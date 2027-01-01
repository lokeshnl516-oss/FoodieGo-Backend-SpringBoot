package com.foodiego.controller;

import com.foodiego.dto.*;
import com.foodiego.entity.FoodItem;
import com.foodiego.entity.Order;
import com.foodiego.service.FoodItemService;
import com.foodiego.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.math.BigDecimal;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "*")
public class AdminRestController {

    @Autowired
    private FoodItemService foodItemService;

    @Autowired
    private OrderService orderService;

    @GetMapping("/dashboard")
    public ResponseEntity<ApiResponse<Object>> getDashboard() {
        long totalItems = foodItemService.getAllFoodItems().size();
        long totalOrders = orderService.getAllOrders().size();
        BigDecimal totalRevenue = orderService.getAllOrders().stream()
            .map(Order::getTotalAmount)
            .reduce(BigDecimal.ZERO, BigDecimal::add);

        return ResponseEntity.ok(ApiResponse.success("Dashboard stats", 
            new Object() {
                public long getTotalItems() { return totalItems; }
                public long getTotalOrders() { return totalOrders; }
                public BigDecimal getTotalRevenue() { return totalRevenue; }
            }));
    }

    @GetMapping("/food-items")
    public ResponseEntity<ApiResponse<List<FoodItemDTO>>> getAllFoodItems() {
        List<FoodItem> items = foodItemService.getAllFoodItems();
        List<FoodItemDTO> dtos = items.stream()
            .map(item -> new FoodItemDTO(item.getItemId(), item.getName(), item.getCategory(),
                item.getDescription(), item.getPrice(), item.getIsAvailable()))
            .collect(Collectors.toList());
        return ResponseEntity.ok(ApiResponse.success("Food items retrieved", dtos));
    }

    @PostMapping("/food-items")
    public ResponseEntity<ApiResponse<FoodItemDTO>> createFoodItem(@RequestBody FoodItemDTO dto) {
        FoodItem item = new FoodItem();
        item.setName(dto.getName());
        item.setCategory(dto.getCategory());
        item.setDescription(dto.getDescription());
        item.setPrice(dto.getPrice());
        item.setIsAvailable(true);

        FoodItem saved = foodItemService.addFoodItem(item);
        FoodItemDTO response = new FoodItemDTO(saved.getItemId(), saved.getName(), saved.getCategory(),
            saved.getDescription(), saved.getPrice(), saved.getIsAvailable());

        return ResponseEntity.status(HttpStatus.CREATED)
            .body(ApiResponse.success("Food item created", response));
    }

    @PutMapping("/food-items/{itemId}")
    public ResponseEntity<ApiResponse<FoodItemDTO>> updateFoodItem(@PathVariable Integer itemId, @RequestBody FoodItemDTO dto) {
        FoodItem item = foodItemService.getFoodItemById(itemId);
        if (item == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(ApiResponse.error(404, "Food item not found"));
        }

        item.setName(dto.getName());
        item.setCategory(dto.getCategory());
        item.setDescription(dto.getDescription());
        item.setPrice(dto.getPrice());

        FoodItem updated = foodItemService.updateFoodItem(item);
        FoodItemDTO response = new FoodItemDTO(updated.getItemId(), updated.getName(), updated.getCategory(),
            updated.getDescription(), updated.getPrice(), updated.getIsAvailable());

        return ResponseEntity.ok(ApiResponse.success("Food item updated", response));
    }

    @DeleteMapping("/food-items/{itemId}")
    public ResponseEntity<ApiResponse<Void>> deleteFoodItem(@PathVariable Integer itemId) {
        FoodItem item = foodItemService.getFoodItemById(itemId);
        if (item == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(ApiResponse.error(404, "Food item not found"));
        }

        foodItemService.deleteFoodItem(itemId);
        return ResponseEntity.ok(ApiResponse.success("Food item deleted", null));
    }

    @GetMapping("/orders")
    public ResponseEntity<ApiResponse<List<OrderResponse>>> getAllOrders() {
        List<Order> orders = orderService.getAllOrders();
        List<OrderResponse> responses = orders.stream()
            .map(this::convertToOrderResponse)
            .collect(Collectors.toList());
        return ResponseEntity.ok(ApiResponse.success("All orders", responses));
    }

    @PutMapping("/orders/{orderId}/status")
    public ResponseEntity<ApiResponse<OrderResponse>> updateOrderStatus(@PathVariable Integer orderId, 
                                                                        @RequestParam String status) {
        Order order = orderService.updateOrderStatus(orderId, status);
        if (order != null) {
            return ResponseEntity.ok(ApiResponse.success("Order status updated", convertToOrderResponse(order)));
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
            .body(ApiResponse.error(404, "Order not found"));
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
