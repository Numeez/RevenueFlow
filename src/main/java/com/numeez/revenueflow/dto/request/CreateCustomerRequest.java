package com.numeez.revenueflow.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateCustomerRequest {
    @NotBlank
    private  String firstName;

    @NotBlank
    private String lastName;
    @NotBlank
    @Email
    private String email;

    private String phoneNumber;

}
