package com.numeez.revenueflow.specification;

import com.numeez.revenueflow.entity.Customer;
import com.numeez.revenueflow.entity.enums.CustomerStatus;
import org.springframework.data.jpa.domain.Specification;

public final class CustomerSpecification {
    public static Specification<Customer> hasStatus(CustomerStatus status){
        if (status == null) {
            return null;
        }
        return (root, query, criteriaBuilder) ->
                criteriaBuilder.equal(root.get("status"),status);

    }
    public static Specification<Customer> hasFirstName(String firstName){
        if (firstName==null || firstName.isBlank()) {
            return null;
        }
        return (root, query, criteriaBuilder) ->
                criteriaBuilder.like(criteriaBuilder.lower(root.get("firstName")), "%"+firstName.toLowerCase()+"%");

    }
    public static Specification<Customer> hasLastName(String lastName){
        if (lastName==null || lastName.isBlank()) {
            return null;
        }
        return (root, query, criteriaBuilder) ->
                criteriaBuilder.like(criteriaBuilder.lower(root.get("lastName")), "%"+lastName.toLowerCase()+"%");

    }
    public static Specification<Customer> hasEmail(String email){
        if (email==null || email.isBlank()) {
            return null;
        }
        return (root, query, criteriaBuilder) ->
                criteriaBuilder.equal(root.get("email"), email);

    }
    public static Specification<Customer> hasPhoneNumber(String phoneNumber){
        if (phoneNumber==null || phoneNumber.isBlank()) {
            return null;
        }
        return (root, query, criteriaBuilder) ->
                criteriaBuilder.equal(root.get("phoneNumber"), phoneNumber);

    }
}
