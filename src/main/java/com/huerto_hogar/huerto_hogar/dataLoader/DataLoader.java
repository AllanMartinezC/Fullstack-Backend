package com.huerto_hogar.huerto_hogar.dataLoader;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder; // ✅ Importar
import org.springframework.stereotype.Component;
import com.huerto_hogar.huerto_hogar.model.Producto;
import com.huerto_hogar.huerto_hogar.model.Usuario; // ✅ Importar
import com.huerto_hogar.huerto_hogar.model.Role;    // ✅ Importar
import com.huerto_hogar.huerto_hogar.model.Categoria;
import com.huerto_hogar.huerto_hogar.repository.CategoriaRepository;
import com.huerto_hogar.huerto_hogar.repository.ProductoRepository;
import com.huerto_hogar.huerto_hogar.repository.UsuarioRepository; // ✅ Importar

import java.time.LocalDate; // ✅ Para la fecha de nacimiento

@Component
public class DataLoader implements CommandLineRunner {

    @Autowired
    private CategoriaRepository categoriaRepository;

    @Autowired
    private ProductoRepository productoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository; // ✅ Nuevo

    @Autowired
    private PasswordEncoder passwordEncoder; // ✅ Nuevo (para encriptar la clave del admin)

    @Override
    public void run(String... args) throws Exception{
        // 1. Cargar Categorías y Productos (Tu código original)
        if (productoRepository.findAll().isEmpty()) {
            Categoria frutas = new Categoria(null, "Frutas");
            Categoria verduras = new Categoria(null, "Verduras");
            Categoria organico = new Categoria(null, "Orgánico");

            frutas = categoriaRepository.save(frutas);
            verduras = categoriaRepository.save(verduras);
            organico = categoriaRepository.save(organico);
            
            // Frutas
            Producto p1 = new Producto(null, "Manzanas Fuji", 1200.0, "/images/manzanasFuji.jpg", frutas);
            Producto p2 = new Producto(null, "Naranjas Valencia", 1000.0, "/images/naranjas_valencia.jpg", frutas);
            Producto p3 = new Producto(null, "Plátanos Cavendish", 800.0, "/images/Cavendish_Banannas.jpg", frutas);

            // Verduras
            Producto p4 = new Producto(null, "Zanahorias Orgánicas", 900.0, "/images/zanahoria.jpg", verduras);
            Producto p5 = new Producto(null, "Brocoli", 900.0, "/images/broccoli.jpg", verduras);
            Producto p6 = new Producto(null, "Miel Orgánica", 5000.0, "/images/miel-organica.jpg", verduras); 
            Producto p7 = new Producto(null, "Pimientos", 1500.0, "/images/pimientos.jpg", verduras);
            Producto p8 = new Producto(null, "Espinaca", 900.0, "/images/espinacas.png", verduras);
            
            // Orgánico
            Producto p9 = new Producto(null, "Aceite de Oliva", 900.0, "/images/aceite_oliva.jpg", organico);

            productoRepository.saveAll(java.util.List.of(p1, p2, p3, p4, p5, p6, p7, p8, p9));
            
            System.out.println("✅ Productos cargados.");
        }

        // 2. CREAR USUARIO ADMINISTRADOR (Si no existe)

       String emailAdmin = "superadmin@huertohogar.cl";

        if (usuarioRepository.findByEmail(emailAdmin).isEmpty()) {
            Usuario admin = new Usuario();
            admin.setNombre("Administrador");
            admin.setApellido("Sistema");
            admin.setEmail(emailAdmin); 
            admin.setFechaNacimiento(LocalDate.of(1990, 1, 1)); 
            admin.setPassword(passwordEncoder.encode("admin123")); 
            admin.setRole(Role.ADMIN); 

            usuarioRepository.save(admin);
            System.out.println("👑 Usuario SUPERADMIN creado: " + emailAdmin);
    }
}
}