package com.numeez.revenueflow.controller;

import com.numeez.revenueflow.dto.request.CreateCustomerRequest;
import com.numeez.revenueflow.dto.request.CustomerSearchRequest;
import com.numeez.revenueflow.dto.request.UpdateCustomerRequest;
import com.numeez.revenueflow.dto.response.CustomerResponse;
import com.numeez.revenueflow.dto.response.PageResponse;
import com.numeez.revenueflow.service.CustomerService;
import jakarta.validation.Valid;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;

import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;


import java.util.Map;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/customers")
public class CustomerController {
    private final CustomerService customerService;
    @PostMapping
    public ResponseEntity<CustomerResponse>createCustomer(@Valid @RequestBody  CreateCustomerRequest request){
        var response = customerService.createCustomer(request);
         return ResponseEntity.status(HttpStatus.CREATED).body(response);

    }
    @GetMapping("/{id}")
    public ResponseEntity<CustomerResponse>getCustomerById(@PathVariable UUID id){
        var response  = customerService.getCustomerById(id);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping
    public ResponseEntity<PageResponse<CustomerResponse>>getCustomers(@PageableDefault(
            size = 10,
            sort = "createdAt",
            direction = Sort.Direction.DESC
    ) Pageable pageable ){
        return ResponseEntity.status(HttpStatus.OK).body(customerService.getCustomers(pageable));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CustomerResponse>updateCustomer(
            @PathVariable UUID id,
    @Valid @RequestBody UpdateCustomerRequest body){
            return ResponseEntity.ok(customerService.updateCustomer(body,id));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCustomer(
            @PathVariable UUID id){
        customerService.deleteCustomer(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @GetMapping("/search")
    public ResponseEntity<PageResponse<CustomerResponse>>searchCustomers(CustomerSearchRequest request,Pageable pageable){
       return ResponseEntity.ok(customerService.searchCustomer(request,pageable));
    }


}
