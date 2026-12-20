
package com.beautystudio.product.repository;

import com.beautystudio.product.entity.Product;
import com.beautystudio.product.entity.ProductStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {

    // 依商品狀態查詢
    List<Product> findByStatus(ProductStatus status);

    // 依商品名稱模糊搜尋
    List<Product> findByProductNameContainingIgnoreCase(String productName);

    // 查詢正常販售的商品
    List<Product> findByStatusOrderByIdDesc(ProductStatus status);
}
