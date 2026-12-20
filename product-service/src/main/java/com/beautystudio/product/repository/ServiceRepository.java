package com.beautystudio.product.repository;

import com.beautystudio.product.entity.Service;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ServiceRepository extends JpaRepository<Service, Long> {

    List<Service> findAllByOrderByIdAsc();

    List<Service> findAllByActiveTrueOrderByIdAsc();

}
