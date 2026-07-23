package com.numeez.revenueflow.service.impl;

import com.numeez.revenueflow.dto.request.CreateCustomerRequest;
import com.numeez.revenueflow.dto.request.CustomerSearchRequest;
import com.numeez.revenueflow.dto.request.UpdateCustomerRequest;
import com.numeez.revenueflow.dto.response.CustomerResponse;
import com.numeez.revenueflow.dto.response.PageResponse;
import com.numeez.revenueflow.entity.Customer;
import com.numeez.revenueflow.entity.enums.CustomerStatus;
import com.numeez.revenueflow.exception.CustomerAlreadyExistsException;
import com.numeez.revenueflow.exception.CustomerNotFoundException;
import com.numeez.revenueflow.mapper.CustomerMapper;
import com.numeez.revenueflow.repository.CustomerRepository;
import com.numeez.revenueflow.service.CustomerService;

import com.numeez.revenueflow.specification.CustomerSpecification;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.data.jpa.domain.Specification;
import  org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j

public class CustomerServiceImpl implements CustomerService {
    private final CustomerRepository customerRepository;
    private final CustomerMapper customerMapper;


    @Transactional
    @Override
    public CustomerResponse createCustomer(CreateCustomerRequest request) {
        log.info("Incoming request for create user with email: {}",request.getEmail());
        var existingCustomer = customerRepository.findByEmail(request.getEmail());
        if (existingCustomer.isPresent()){
            log.warn("customer already exists");
            throw new CustomerAlreadyExistsException(request.getEmail());
        }
        var customerEntity = customerMapper.toEntity(request);
        var result = customerRepository.save(customerEntity);
        log.info("User created with email {} and id {}",result.getEmail(),result.getId());
        log.info("Saved entity: {}", result);
        log.info("createdAt = {}", result.getCreatedAt());
        log.info("updatedAt = {}", result.getUpdatedAt());
        return customerMapper.toResponse(result);



    }

    @Transactional
    @Override
    public CustomerResponse getCustomerById(UUID id) {
        var customer = customerRepository.findById(id).orElseThrow(()-> new CustomerNotFoundException(id));
        return customerMapper.toResponse(customer);
    }
    @Transactional(readOnly = true)
    @Override
    public PageResponse<CustomerResponse> getCustomers(Pageable pageable) {
        var response  = customerRepository.findCustomerByStatus(CustomerStatus.ACTIVE,pageable);
        return customerMapper.toPageResponse(response);
    }

    @Transactional
    @Override
    public CustomerResponse updateCustomer(UpdateCustomerRequest request, UUID id) {
        var existingCustomer = customerRepository.findByEmail(request.getEmail());

        if (existingCustomer.isPresent() &&
                !existingCustomer.get().getId().equals(id)) {
            throw new CustomerAlreadyExistsException(request.getEmail());
        }
           var customer =  customerRepository.findById(id).orElseThrow(()->  new CustomerNotFoundException(id));
           customer.setEmail(request.getEmail());
           customer.setFirstName(request.getFirstName());
           customer.setLastName(request.getLastName());
           customer.setPhoneNumber(request.getPhoneNumber());
           return customerMapper.toResponse(customer);
    }
    @Transactional
    @Override
    public void deleteCustomer(UUID id) {
        Customer customer = customerRepository.findById(id).orElseThrow(()-> new CustomerNotFoundException(id));
        if (customer.getStatus()==CustomerStatus.INACTIVE){
            throw  new CustomerNotFoundException(id);
        }
        customer.setStatus(CustomerStatus.INACTIVE);
    }

    @Override
    public PageResponse<CustomerResponse> searchCustomer(CustomerSearchRequest request, Pageable pageable) {
        Specification<Customer>  specification = Specification
                .where(CustomerSpecification.hasStatus(request.getStatus()))
                .and(CustomerSpecification.hasFirstName(request.getFirstName()))
                .and(CustomerSpecification.hasLastName(request.getLastName()))
                .and(CustomerSpecification.hasEmail(request.getEmail()))
                .and(CustomerSpecification.hasPhoneNumber(request.getPhoneNumber()));
        var result = customerRepository.findAll(specification,pageable);
        return customerMapper.toPageResponse(result);
    }
}
