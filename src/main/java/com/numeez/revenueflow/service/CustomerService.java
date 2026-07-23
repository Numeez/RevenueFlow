package com.numeez.revenueflow.service;

import com.numeez.revenueflow.dto.request.*;
import com.numeez.revenueflow.dto.response.AuthResponse;
import com.numeez.revenueflow.dto.response.CustomerResponse;
import com.numeez.revenueflow.dto.response.PageResponse;
import org.springframework.data.domain.Pageable;

import java.util.UUID;



public interface CustomerService {
    CustomerResponse createCustomer(CreateCustomerRequest request);
    CustomerResponse getCustomerById(UUID id);
    PageResponse<CustomerResponse> getCustomers(Pageable pageable);
    CustomerResponse updateCustomer(UpdateCustomerRequest request, UUID id);
    void deleteCustomer(UUID id);
    PageResponse<CustomerResponse> searchCustomer(CustomerSearchRequest request,Pageable pageable);
}
