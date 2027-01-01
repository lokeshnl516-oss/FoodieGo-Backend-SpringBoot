package com.foodiego.repository;

import com.foodiego.entity.Order;
import com.foodiego.entity.Order.OrderStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Integer> {
    List<Order> findByUser_UserIdOrderByOrderDateDesc(Integer userId);
    List<Order> findByStatusOrderByOrderDateDesc(OrderStatus status);
    long countByStatus(OrderStatus status);
}
