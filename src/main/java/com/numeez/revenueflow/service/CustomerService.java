package com.numeez.revenueflow.service;

import com.numeez.revenueflow.dto.request.CreateCustomerRequest;
import com.numeez.revenueflow.dto.response.CustomerResponse;


public interface CustomerService {
    CustomerResponse createCustomer(CreateCustomerRequest request);
}
