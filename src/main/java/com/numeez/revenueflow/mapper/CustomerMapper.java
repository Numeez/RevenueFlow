package com.numeez.revenueflow.mapper;

import com.numeez.revenueflow.dto.request.CreateCustomerRequest;
import com.numeez.revenueflow.dto.response.CustomerResponse;
import com.numeez.revenueflow.dto.response.PageResponse;
import com.numeez.revenueflow.entity.Customer;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

@Component
public class CustomerMapper {
    public Customer toEntity(CreateCustomerRequest request){
        return Customer.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .email(request.getEmail())
                .phoneNumber(request.getPhoneNumber())
                .build();

    }
    public CustomerResponse toResponse(Customer customer){
        return CustomerResponse.builder()
                .id(customer.getId())
                .firstName(customer.getFirstName())
                .lastName(customer.getLastName())
                .email(customer.getEmail())
                .phoneNumber(customer.getPhoneNumber())
                .status(customer.getStatus())
                .createdAt(customer.getCreatedAt())
                .updatedAt(customer.getUpdatedAt())
                .build();
    }
    public PageResponse<CustomerResponse> toPageResponse(Page<Customer> customerPage){
            var list = customerPage.map(this::toResponse).toList();
            return PageResponse.<CustomerResponse>builder()
                    .data(list)
                    .hasNext(customerPage.hasNext())
                    .hasPrevious(customerPage.hasPrevious())
                    .size(customerPage.getSize())
                    .totalPages(customerPage.getTotalPages())
                    .page(customerPage.getNumber())
                    .totalElements(customerPage.getTotalElements())
                    .build();


    }
}
