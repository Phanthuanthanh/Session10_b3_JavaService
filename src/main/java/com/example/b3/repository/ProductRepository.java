package com.example.b3.repository;

import com.example.b3.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, Long> {

    boolean existsBySku(String sku);

    @Query("SELECT p.quantity FROM Product p WHERE p.sku = :sku")
    Optional<Long> getQuantityBySku(@Param("sku") String sku);

    List<Product> findByQuantityLessThan(Long quantity);

    @Modifying
    @Query("UPDATE Product p SET p.quantity = p.quantity + :qty WHERE p.sku = :sku")
    void importProductBySku(@Param("sku") String sku, @Param("qty") Long qty);

    @Modifying
    @Query("UPDATE Product p SET p.quantity = p.quantity - :qty WHERE p.sku = :sku")
    void exportProductBySku(@Param("sku") String sku, @Param("qty") Long qty);
}