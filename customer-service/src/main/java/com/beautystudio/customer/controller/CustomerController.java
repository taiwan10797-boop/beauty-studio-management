
package com.beautystudio.customer.controller;

import com.beautystudio.customer.dto.CreateCustomerRequest;
import com.beautystudio.customer.dto.CustomerResponse;
import com.beautystudio.customer.dto.UpdateCustomerRequest;
import com.beautystudio.customer.entity.Customer;
import com.beautystudio.customer.service.CustomerService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    // 查詢顧客：五種角色皆可
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER', 'BEAUTICIAN', 'RECEPTIONIST', 'STAFF')")
    @GetMapping
    public List<CustomerResponse> getAllCustomers() {
        return customerService.getAllCustomers();
    }

    // 查詢已封存顧客：只有 ADMIN、MANAGER
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER')")
    @GetMapping("/archived")
    public List<CustomerResponse> getArchivedCustomers() {
        return customerService.getArchivedCustomers();
    }

    // 查詢單筆顧客：五種角色皆可
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER', 'BEAUTICIAN', 'RECEPTIONIST', 'STAFF')")
    @GetMapping("/{id}")
    public ResponseEntity<CustomerResponse> getCustomerById(
            @PathVariable Long id) {

        return customerService.getCustomerById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // 新增顧客：ADMIN、MANAGER、RECEPTIONIST
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER', 'RECEPTIONIST')")
    @PostMapping
    public ResponseEntity<CustomerResponse> createCustomer(
            @Valid @RequestBody CreateCustomerRequest request) {

        Customer customer = new Customer();
        customer.setName(request.getName());
        customer.setPhone(request.getPhone());
        customer.setEmail(request.getEmail());
        customer.setBirthday(request.getBirthday());
        customer.setNotes(request.getNotes());

        CustomerResponse savedCustomer =
                customerService.createCustomer(customer);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(savedCustomer);
    }

    // 修改顧客：ADMIN、MANAGER、RECEPTIONIST
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER', 'RECEPTIONIST')")
    @PutMapping("/{id}")
    public ResponseEntity<CustomerResponse> updateCustomer(
            @PathVariable Long id,
            @Valid @RequestBody UpdateCustomerRequest request) {

        Customer customerDetails = new Customer();
        customerDetails.setName(request.getName());
        customerDetails.setPhone(request.getPhone());
        customerDetails.setEmail(request.getEmail());
        customerDetails.setBirthday(request.getBirthday());
        customerDetails.setNotes(request.getNotes());

        return customerService.updateCustomer(id, customerDetails)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // 封存顧客：只有 ADMIN、MANAGER
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCustomer(
            @PathVariable Long id) {

        if (customerService.deleteCustomer(id)) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.notFound().build();
    }

    // 恢復已封存顧客：只有 ADMIN、MANAGER
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER')")
    @PatchMapping("/{id}/restore")
    public ResponseEntity<Void> restoreCustomer(
            @PathVariable Long id) {

        if (customerService.restoreCustomer(id)) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.notFound().build();
    }
}
