package com.tp.customerservice.repository;

import com.tp.customerservice.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CustomerRepository extends JpaRepository<Customer, Long> {

    List<Customer> findByDeletedFalse();

    Optional<Customer> findByIdAndDeletedFalse(Long id);

    boolean existsByDocument(String document);
}
