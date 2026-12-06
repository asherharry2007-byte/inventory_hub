
package com.ecommerce.Ecommerce.order.repository;

import com.ecommerce.Ecommerce.order.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {

    List<Order> findByUserIdOrderByOrderDateDesc(Long userId);
}
