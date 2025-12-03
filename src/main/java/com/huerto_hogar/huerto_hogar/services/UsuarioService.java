package com.huerto_hogar.huerto_hogar.services;

import com.huerto_hogar.huerto_hogar.model.Usuario;
import com.huerto_hogar.huerto_hogar.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    public List<Usuario> listarUsuarios() {
        return usuarioRepository.findAll();
    }

    public Optional<Usuario> obtenerUsuarioPorId(Long id) {
        return usuarioRepository.findById(id);
    }

    public Usuario guardarUsuario(Usuario usuario) {
        return usuarioRepository.save(usuario);
    }

    public void eliminarUsuario(Long id) {
        usuarioRepository.deleteById(id);
    }

    // ✅ NUEVO MÉTODO NECESARIO PARA EL AUTH CONTROLLER
    public Optional<Usuario> obtenerUsuarioPorEmail(String email) {
        return usuarioRepository.findByEmail(email);
    }

    // ⚠️ Nota: Este método 'login' compara texto plano. 
    // Para JWT usamos la validación en el AuthController con BCrypt, 
    // así que usaremos 'obtenerUsuarioPorEmail' en su lugar.
    public Optional<Usuario> login(String email, String password) {
        Optional<Usuario> usuarioOpt = usuarioRepository.findByEmail(email);
        if (usuarioOpt.isPresent() && usuarioOpt.get().getPassword().equals(password)) {
            return usuarioOpt;
        }
        return Optional.empty();
    }
}