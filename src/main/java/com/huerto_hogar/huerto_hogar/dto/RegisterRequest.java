package com.huerto_hogar.huerto_hogar.dto;

import lombok.Data;
import java.time.LocalDate; 

@Data
public class RegisterRequest {
    private String nombre;
    private String apellido;
    private String email;
    private String password;

    private LocalDate fechaNacimiento;
}