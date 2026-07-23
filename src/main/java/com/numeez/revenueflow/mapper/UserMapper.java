package com.numeez.revenueflow.mapper;

import com.numeez.revenueflow.dto.request.RegisterRequest;
import com.numeez.revenueflow.entity.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {
    public User toUser(RegisterRequest request){
        return User.builder()
                .username(request.getUsername())
                .role(request.getRole())
                .build();
    }
}
