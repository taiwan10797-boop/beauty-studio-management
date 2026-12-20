
package com.beautystudio.product.controller;

import com.beautystudio.product.dto.ProductRequest;
import com.beautystudio.product.dto.ProductResponse;
import com.beautystudio.product.service.ProductService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // 查詢所有商品
    @GetMapping
    public List<ProductResponse> getAllProducts() {
        return productService.getAllProducts();
    }

    // 查詢單一商品
    @GetMapping("/{id}")
    public ProductResponse getProductById(@PathVariable Long id) {
        return productService.getProductById(id);
    }

    // 新增商品：ADMIN
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasRole('ADMIN')")
    public ProductResponse createProduct(
            @Valid @RequestBody ProductRequest request) {
        return productService.createProduct(request);
    }

    // 修改商品：ADMIN
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ProductResponse updateProduct(
            @PathVariable Long id,
            @Valid @RequestBody ProductRequest request) {
        return productService.updateProduct(id, request);
    }

    // 暫時下架：ADMIN
    @PatchMapping("/{id}/off-shelf")
    @PreAuthorize("hasRole('ADMIN')")
    public ProductResponse takeOffShelf(@PathVariable Long id) {
        return productService.takeOffShelf(id);
    }

    // 重新上架：ADMIN
    @PatchMapping("/{id}/on-shelf")
    @PreAuthorize("hasRole('ADMIN')")
    public ProductResponse putOnShelf(@PathVariable Long id) {
        return productService.putOnShelf(id);
    }

    // 永久停售：ADMIN
    @PatchMapping("/{id}/discontinue")
    @PreAuthorize("hasRole('ADMIN')")
    public ProductResponse discontinueProduct(@PathVariable Long id) {
        return productService.discontinueProduct(id);
    }
}
