package com.numeez.revenueflow.dto.response;


import com.numeez.revenueflow.entity.enums.CustomerStatus;

import lombok.*;

import java.time.Instant;
import java.util.UUID;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CustomerResponse {
    private UUID id;
    private  String firstName;
    private String lastName;
    private String email;
    private String phoneNumber;
    private CustomerStatus status;
    private Instant createdAt;
    private Instant updatedAt;
}
