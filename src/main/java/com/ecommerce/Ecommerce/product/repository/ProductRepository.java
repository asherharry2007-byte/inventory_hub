
package com.ecommerce.Ecommerce.product.repository;

import java.math.BigDecimal;
import com.ecommerce.Ecommerce.product.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findByCategoryId(Long categoryId);
    List<Product> findByPriceBetween(BigDecimal minPrice, BigDecimal maxPrice);
    List<Product> findByProductNameContainingIgnoreCase(String productName);
}
