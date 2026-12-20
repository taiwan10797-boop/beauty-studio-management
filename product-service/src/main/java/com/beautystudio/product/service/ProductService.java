
package com.beautystudio.product.service;

import com.beautystudio.product.dto.ProductRequest;
import com.beautystudio.product.dto.ProductResponse;
import com.beautystudio.product.entity.Product;
import com.beautystudio.product.entity.ProductStatus;
import com.beautystudio.product.repository.ProductRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // 新增商品
    public ProductResponse createProduct(ProductRequest request) {
        Product product = new Product();
        product.setProductName(request.getProductName());
        product.setDescription(request.getDescription());
        product.setPrice(request.getPrice());
        product.setStatus(ProductStatus.ACTIVE);

        return toResponse(productRepository.save(product));
    }

    // 查詢所有商品
    @Transactional(readOnly = true)
    public List<ProductResponse> getAllProducts() {
        return productRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    // 查詢單一商品
    @Transactional(readOnly = true)
    public ProductResponse getProductById(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("找不到商品，ID：" + id));

        return toResponse(product);
    }

    // 更新商品
    public ProductResponse updateProduct(Long id, ProductRequest request) {
        Product product = productRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("找不到商品，ID：" + id));

        if (product.getStatus() == ProductStatus.DISCONTINUED) {
            throw new IllegalStateException("永久停售的商品不可修改");
        }

        product.setProductName(request.getProductName());
        product.setDescription(request.getDescription());
        product.setPrice(request.getPrice());

        return toResponse(productRepository.save(product));
    }

    // 暫時下架
    public ProductResponse takeOffShelf(Long id) {
        Product product = findProduct(id);

        if (product.getStatus() == ProductStatus.DISCONTINUED) {
            throw new IllegalStateException("永久停售的商品不可下架");
        }

        product.setStatus(ProductStatus.OFF_SHELF);
        return toResponse(productRepository.save(product));
    }

    // 重新上架
    public ProductResponse putOnShelf(Long id) {
        Product product = findProduct(id);

        if (product.getStatus() == ProductStatus.DISCONTINUED) {
            throw new IllegalStateException("永久停售的商品不可重新上架");
        }

        product.setStatus(ProductStatus.ACTIVE);
        return toResponse(productRepository.save(product));
    }

    // 永久停售
    public ProductResponse discontinueProduct(Long id) {
        Product product = findProduct(id);
        product.setStatus(ProductStatus.DISCONTINUED);

        return toResponse(productRepository.save(product));
    }

    private Product findProduct(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("找不到商品，ID：" + id));
    }

    private ProductResponse toResponse(Product product) {
        ProductResponse response = new ProductResponse();
        response.setId(product.getId());
        response.setProductName(product.getProductName());
        response.setDescription(product.getDescription());
        response.setPrice(product.getPrice());
        response.setStatus(product.getStatus());
        response.setCreatedAt(product.getCreatedAt());
        response.setUpdatedAt(product.getUpdatedAt());

        return response;
    }
}
