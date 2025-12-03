package com.huerto_hogar.huerto_hogar.repository;

import com.huerto_hogar.huerto_hogar.model.Carrito;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface CarritoRepository extends JpaRepository<Carrito, Long> {
    Optional<Carrito> findByUsuarioEmail(String email);
}