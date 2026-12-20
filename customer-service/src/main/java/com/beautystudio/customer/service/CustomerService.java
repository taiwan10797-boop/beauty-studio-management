
package com.beautystudio.customer.service;

import com.beautystudio.customer.dto.CustomerResponse;
import com.beautystudio.customer.entity.Customer;
import com.beautystudio.customer.exception.DuplicatePhoneException;
import com.beautystudio.customer.repository.CustomerRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional(readOnly = true)
public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    // 查詢所有未封存顧客
    public List<CustomerResponse> getAllCustomers() {
        return customerRepository.findAllByDeletedFalseOrderByIdAsc()
                .stream()
                .map(CustomerResponse::new)
                .toList();
    }

    // 查詢所有已封存顧客
    public List<CustomerResponse> getArchivedCustomers() {
        return customerRepository.findAllByDeletedTrueOrderByIdAsc()
                .stream()
                .map(CustomerResponse::new)
                .toList();
    }

    // 依照 ID 查詢未封存顧客
    public Optional<CustomerResponse> getCustomerById(Long id) {
        return customerRepository.findByIdAndDeletedFalse(id)
                .map(CustomerResponse::new);
    }

    // 新增顧客
    @Transactional
    public CustomerResponse createCustomer(Customer customer) {

        if (customerRepository.existsByPhone(customer.getPhone())) {
            throw new DuplicatePhoneException("此電話號碼已經被使用");
        }

        customer.setDeleted(false);

        Customer savedCustomer = customerRepository.save(customer);

        return new CustomerResponse(savedCustomer);
    }

    // 更新顧客
    @Transactional
    public Optional<CustomerResponse> updateCustomer(
            Long id, Customer customerDetails) {

        return customerRepository.findByIdAndDeletedFalse(id)
                .map(customer -> {

                    boolean phoneExists =
                            customerRepository.existsByPhoneAndIdNot(
                                    customerDetails.getPhone(), id);

                    if (phoneExists) {
                        throw new DuplicatePhoneException(
                                "此電話號碼已經被其他顧客使用");
                    }

                    customer.setName(customerDetails.getName());
                    customer.setPhone(customerDetails.getPhone());
                    customer.setEmail(customerDetails.getEmail());
                    customer.setBirthday(customerDetails.getBirthday());
                    customer.setNotes(customerDetails.getNotes());

                    Customer savedCustomer =
                            customerRepository.save(customer);

                    return new CustomerResponse(savedCustomer);
                });
    }

    // 封存顧客（軟刪除）
    @Transactional
    public boolean deleteCustomer(Long id) {

        return customerRepository.findByIdAndDeletedFalse(id)
                .map(customer -> {
                    customer.setDeleted(true);
                    customerRepository.save(customer);
                    return true;
                })
                .orElse(false);
    }

    // 恢復已封存顧客
    @Transactional
    public boolean restoreCustomer(Long id) {

        return customerRepository.findByIdAndDeletedTrue(id)
                .map(customer -> {
                    customer.setDeleted(false);
                    customerRepository.save(customer);
                    return true;
                })
                .orElse(false);
    }
}
