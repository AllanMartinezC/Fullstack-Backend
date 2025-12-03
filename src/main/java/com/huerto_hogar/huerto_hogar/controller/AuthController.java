package com.huerto_hogar.huerto_hogar.controller;

import com.huerto_hogar.huerto_hogar.dto.LoginRequest;
import com.huerto_hogar.huerto_hogar.dto.RegisterRequest;
import com.huerto_hogar.huerto_hogar.model.Role;
import com.huerto_hogar.huerto_hogar.model.Usuario;
import com.huerto_hogar.huerto_hogar.repository.UsuarioRepository;
import com.huerto_hogar.huerto_hogar.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.Period;
import java.util.Collections;
import java.util.Optional;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "http://localhost:5173")
public class AuthController {

    @Autowired
    private UsuarioRepository usuarioRepository;
    @Autowired
    private JwtUtil jwtUtil;
    @Autowired
    private PasswordEncoder passwordEncoder;

    // LOGIN
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginData) {
        Optional<Usuario> usuarioOpt = usuarioRepository.findByEmail(loginData.getEmail());
        
        if (usuarioOpt.isPresent()) {
            Usuario usuario = usuarioOpt.get(); 
            
            if (passwordEncoder.matches(loginData.getPassword(), usuario.getPassword())) {
                String token = jwtUtil.generarToken(usuario.getEmail(), usuario.getRole().name());
                
                return ResponseEntity.ok(Collections.singletonMap("token", token));
            }
        }
        return ResponseEntity.status(401).body(Collections.singletonMap("error", "Credenciales inválidas"));
    }

    // REGISTRO
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest request) {
        
        // 1. Validar email existente
        if (usuarioRepository.findByEmail(request.getEmail()).isPresent()) {
             return ResponseEntity.badRequest().body(Collections.singletonMap("error", "El correo ya está registrado"));
        }

        // 2. Validar Mayoría de Edad
        if (request.getFechaNacimiento() != null) {
            int edad = Period.between(request.getFechaNacimiento(), LocalDate.now()).getYears();
            if (edad < 18) {
                return ResponseEntity.badRequest().body(Collections.singletonMap("error", "Debes ser mayor de 18 años para registrarte"));
            }
        } else {
             return ResponseEntity.badRequest().body(Collections.singletonMap("error", "La fecha de nacimiento es obligatoria"));
        }

        // 3. Crear Usuario
        Usuario user = new Usuario();
        user.setNombre(request.getNombre());
        user.setApellido(request.getApellido());
        user.setFechaNacimiento(request.getFechaNacimiento());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        
        // Asignar rol por defecto
        user.setRole(Role.USER);
        
        // Guardar
        usuarioRepository.save(user);
        
        // 🔄 CAMBIO: Pasamos el email Y el rol al generar el token
        String token = jwtUtil.generarToken(user.getEmail(), user.getRole().name());
        
        return ResponseEntity.ok(Collections.singletonMap("token", token));
    }
}