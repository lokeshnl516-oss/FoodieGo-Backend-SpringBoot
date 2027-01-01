package com.foodiego.service;

import com.foodiego.dto.OrderRequest;
import com.foodiego.entity.Order;
import com.foodiego.entity.Order.OrderStatus;
import com.foodiego.entity.OrderItem;
import com.foodiego.entity.User;
import com.foodiego.entity.FoodItem;
import com.foodiego.repository.OrderRepository;
import com.foodiego.repository.OrderItemRepository;
import com.foodiego.repository.UserRepository;
import com.foodiego.repository.FoodItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.List;
import java.util.ArrayList;
import org.springframework.transaction.annotation.Transactional;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private OrderItemRepository orderItemRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private FoodItemRepository foodItemRepository;

    public Order createOrder(User user, List<OrderItem> items, BigDecimal totalAmount) {
        Order order = new Order();
        order.setUser(user);
        order.setTotalAmount(totalAmount);
        order.setStatus(OrderStatus.PENDING);
        
        Order savedOrder = orderRepository.save(order);
        
        for (OrderItem item : items) {
            item.setOrder(savedOrder);
            orderItemRepository.save(item);
        }
        
        return savedOrder;
    }

    public Order getOrderById(Integer orderId) {
        return orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));
    }

    public List<Order> getUserOrders(Integer userId) {
        return orderRepository.findByUser_UserIdOrderByOrderDateDesc(userId);
    }

    public List<Order> getOrdersByStatus(OrderStatus status) {
        return orderRepository.findByStatusOrderByOrderDateDesc(status);
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public Order updateOrderStatus(Integer orderId, OrderStatus status) {
        Order order = getOrderById(orderId);
        order.setStatus(status);
        return orderRepository.save(order);
    }

    public void cancelOrder(Integer orderId) {
        Order order = getOrderById(orderId);
        if (order.getStatus() != OrderStatus.COMPLETED && order.getStatus() != OrderStatus.CANCELLED) {
            order.setStatus(OrderStatus.CANCELLED);
            orderRepository.save(order);
        }
    }

    public long getPendingOrdersCount() {
        return orderRepository.countByStatus(OrderStatus.PENDING);
    }

    public long getCompletedOrdersCount() {
        return orderRepository.countByStatus(OrderStatus.COMPLETED);
    }

    public List<OrderItem> getOrderItems(Integer orderId) {
        return orderItemRepository.findByOrder_OrderId(orderId);
    }

    @Transactional
    public Order createOrder(String email, List<OrderRequest.OrderItemRequest> items) {
        User user = userRepository.findByEmail(email)
            .orElseThrow(() -> new RuntimeException("User not found"));
        if (items == null || items.isEmpty()) {
            throw new IllegalArgumentException("Order must contain at least one item");
        }
        Order order = new Order();
        order.setUser(user);
        order.setStatus(OrderStatus.PENDING);
        BigDecimal totalAmount = BigDecimal.ZERO;
        List<OrderItem> orderItems = new ArrayList<>();
        for (OrderRequest.OrderItemRequest request : items) {
            if (request == null || request.getItemId() == null || request.getQuantity() == null || request.getQuantity() <= 0) {
                throw new IllegalArgumentException("Invalid item or quantity");
            }
            FoodItem foodItem = foodItemRepository.findById(request.getItemId())
                .orElseThrow(() -> new RuntimeException("Food item not found"));
            if (!Boolean.TRUE.equals(foodItem.getIsAvailable())) {
                throw new IllegalArgumentException("Food item unavailable");
            }
            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(order);
            orderItem.setFoodItem(foodItem);
            orderItem.setQuantity(request.getQuantity());
            orderItem.setPrice(foodItem.getPrice());
            orderItems.add(orderItem);
            totalAmount = totalAmount.add(foodItem.getPrice().multiply(BigDecimal.valueOf(request.getQuantity())));
        }
        order.setTotalAmount(totalAmount);
        order.setOrderItems(orderItems);
        return orderRepository.save(order);
    }

    public List<Order> getUserOrders(String email) {
        User user = userRepository.findByEmail(email)
            .orElseThrow(() -> new RuntimeException("User not found"));
        return orderRepository.findByUser_UserIdOrderByOrderDateDesc(user.getUserId());
    }

    public Order updateOrderStatus(Integer orderId, String status) {
        Order order = getOrderById(orderId);
        order.setStatus(OrderStatus.valueOf(status.toUpperCase()));
        return orderRepository.save(order);
    }
}
