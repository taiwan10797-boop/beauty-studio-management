
package com.beautystudio.product;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(
    scanBasePackages = {
        "com.beautystudio.product",
        "com.beautystudio.security"
    }
)
@EntityScan(
    basePackages = {
        "com.beautystudio.product.entity",
        "com.beautystudio.security.entity"
    }
)
@EnableJpaRepositories(
    basePackages = {
        "com.beautystudio.product.repository",
        "com.beautystudio.security.repository"
    }
)
public class ProductServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(ProductServiceApplication.class, args);
    }
}
