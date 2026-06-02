package com.re.bai01.repository;

import com.re.bai01.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    Optional<Product> findBySku(String sku);

    @Modifying
    @Query("UPDATE Product p SET p.quantity = p.quantity + :quantity WHERE p.sku = :sku")
    int increaseStock(@Param("sku") String sku, @Param("quantity") Integer quantity);

    // Giải pháp tối ưu: Chỉ trừ nếu p.quantity >= :quantity truyền vào (Atomic Update ở tầng DB)
    @Modifying
    @Query("UPDATE Product p SET p.quantity = p.quantity - :quantity WHERE p.sku = :sku AND p.quantity >= :quantity")
    int decreaseStock(@Param("sku") String sku, @Param("quantity") Integer quantity);
}
