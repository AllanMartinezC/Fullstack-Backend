package com.huerto_hogar.huerto_hogar.repository;

import com.huerto_hogar.huerto_hogar.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;


@Repository
public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
    // Si quieres buscar por nombre más adelante
    Optional<Categoria> findByNombre(String nombre);
}