package com.huerto_hogar.huerto_hogar.repository;

import com.huerto_hogar.huerto_hogar.model.Producto;
import com.huerto_hogar.huerto_hogar.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {
    // Buscar todos los productos de una categoría
    List<Producto> findByCategoria(Categoria categoria);
}