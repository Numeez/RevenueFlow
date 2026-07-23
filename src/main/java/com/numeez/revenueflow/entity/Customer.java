package com.numeez.revenueflow.entity;


import com.numeez.revenueflow.entity.enums.CustomerStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.SourceType;
import org.hibernate.annotations.UpdateTimestamp;
import jakarta.validation.constraints.Email;

import java.time.Instant;
import java.util.UUID;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

@Entity
@Table(name = "customers")
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @Column(name = "first_name", nullable = false)
    @NotBlank
    private  String firstName;

    @Column(name = "last_name",nullable = false)
    @NotBlank
    private String lastName;
    @NotBlank
    @Column(nullable = false,unique = true,length = 320)
    @Email
    private String email;

    @Column(name = "phone_number", length = 20)
    private String phoneNumber;


    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Builder.Default
    private CustomerStatus status = CustomerStatus.ACTIVE;
    @CreationTimestamp(source = SourceType.VM)
    @Column(name = "created_at",nullable = false,updatable = false)
    private Instant createdAt;

    @UpdateTimestamp(source = SourceType.VM)
    @Column(name = "updated_at",nullable = false)
    private Instant updatedAt;

}
