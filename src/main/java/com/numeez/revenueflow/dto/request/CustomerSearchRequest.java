package com.numeez.revenueflow.dto.request;


import com.numeez.revenueflow.entity.enums.CustomerStatus;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CustomerSearchRequest {
    private String firstName;
    private String lastName;
    private String email;
    private CustomerStatus status;
    private String phoneNumber;

}
