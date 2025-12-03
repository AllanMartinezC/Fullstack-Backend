package com.huerto_hogar.huerto_hogar.dto;

import lombok.Data;

@Data
public class LoginRequest {
    private String email;
    private String password;
}