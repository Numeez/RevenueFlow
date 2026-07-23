package com.numeez.revenueflow.repository;

import com.numeez.revenueflow.entity.Customer;
import com.numeez.revenueflow.entity.enums.CustomerStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;


@Repository
public interface CustomerRepository extends JpaRepository<Customer,UUID>, JpaSpecificationExecutor<Customer> {
    Optional<Customer> findByEmail(String email);
    Page<Customer> findCustomerByStatus(CustomerStatus status, Pageable pageable);

}


