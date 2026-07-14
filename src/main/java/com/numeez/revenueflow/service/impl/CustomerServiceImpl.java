package com.numeez.revenueflow.service.impl;

import com.numeez.revenueflow.dto.request.CreateCustomerRequest;
import com.numeez.revenueflow.dto.response.CustomerResponse;
import com.numeez.revenueflow.exception.CustomerAlreadyExistsException;
import com.numeez.revenueflow.mapper.CustomerMapper;
import com.numeez.revenueflow.repository.CustomerRepository;
import com.numeez.revenueflow.service.CustomerService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Transactional
public class CustomerServiceImpl implements CustomerService {
    private final CustomerRepository customerRepository;
    private final CustomerMapper customerMapper;

    @Override
    public CustomerResponse createCustomer(CreateCustomerRequest request) {
        var existingCustomer = customerRepository.findByEmail(request.getEmail());
        if (existingCustomer.isPresent()){
            throw new CustomerAlreadyExistsException(request.getEmail());
        }
        var customerEntity = customerMapper.toEntity(request);
        var result = customerRepository.save(customerEntity);
        return customerMapper.toResponse(result);


    }
}
