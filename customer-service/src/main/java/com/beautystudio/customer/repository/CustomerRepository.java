package com.beautystudio.customer.repository;

import com.beautystudio.customer.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {

    // 檢查電話是否存在（包含已封存顧客）
    boolean existsByPhone(String phone);

    // 更新時排除自己，包含已封存顧客
    boolean existsByPhoneAndIdNot(String phone, Long id);

    // 查詢未封存顧客
    List<Customer> findAllByDeletedFalseOrderByIdAsc();

    // 依 ID 查詢未封存顧客
    Optional<Customer> findByIdAndDeletedFalse(Long id);

    List<Customer> findAllByDeletedTrueOrderByIdAsc();

    Optional<Customer> findByIdAndDeletedTrue(Long id);
}
