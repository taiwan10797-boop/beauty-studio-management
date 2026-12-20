
package com.beautystudio.customer;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(
    scanBasePackages = {
        "com.beautystudio.customer",
        "com.beautystudio.security"
    }
)
@EntityScan(
    basePackages = {
        "com.beautystudio.customer.entity",
        "com.beautystudio.security.entity"
    }
)
@EnableJpaRepositories(
    basePackages = {
        "com.beautystudio.customer.repository",
        "com.beautystudio.security.repository"
    }
)
public class CustomerServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(CustomerServiceApplication.class, args);
    }
}
