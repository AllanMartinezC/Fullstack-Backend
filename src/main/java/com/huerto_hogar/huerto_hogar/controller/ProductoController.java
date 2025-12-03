package com.huerto_hogar.huerto_hogar.controller;

import com.huerto_hogar.huerto_hogar.model.Producto;
import com.huerto_hogar.huerto_hogar.repository.ProductoRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
@CrossOrigin(origins = "http://localhost:5173")
@Tag(name = "Productos", description = "Operaciones para la gestión del catálogo de productos")
public class ProductoController {

    @Autowired
    private ProductoRepository productoRepository;

    // LEER TODOS
    @Operation(summary = "Listar todos los productos", description = "Retorna una lista completa de los productos disponibles en la tienda.")
    @GetMapping
    public List<Producto> getAllProductos() {
        return productoRepository.findAll();
    }

    // LEER UNO POR ID
    @Operation(summary = "Obtener producto por ID", description = "Busca y retorna un producto específico basado en su ID único.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Producto encontrado"),
        @ApiResponse(responseCode = "404", description = "Producto no encontrado")
    })
    @GetMapping("/{id}")
    public ResponseEntity<Producto> getProductoById(@PathVariable Long id) {
        return productoRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

   

    // CREAR
    @Operation(summary = "Crear un nuevo producto", description = "Guarda un nuevo producto en la base de datos. Requiere rol de ADMIN.")
    @PostMapping
    public Producto createProducto(@RequestBody Producto producto) {
        return productoRepository.save(producto);
    }

    // ACTUALIZAR
    @Operation(summary = "Actualizar producto", description = "Actualiza los datos de un producto existente. Requiere rol de ADMIN.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Producto actualizado correctamente"),
        @ApiResponse(responseCode = "404", description = "Producto no encontrado para actualizar")
    })
    @PutMapping("/{id}")
    public ResponseEntity<Producto> updateProducto(@PathVariable Long id, @RequestBody Producto productoDetails) {
        return productoRepository.findById(id)
                .map(producto -> {
                    producto.setNombre(productoDetails.getNombre());
                    producto.setPrecio(productoDetails.getPrecio());
                    producto.setImageUrl(productoDetails.getImageUrl());
                    producto.setCategoria(productoDetails.getCategoria());
                    // Agrega aquí otros campos si los tienes
                    return ResponseEntity.ok(productoRepository.save(producto));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // ELIMINAR
    @Operation(summary = "Eliminar producto", description = "Elimina permanentemente un producto de la base de datos. Requiere rol de ADMIN.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Producto eliminado con éxito"),
        @ApiResponse(responseCode = "404", description = "Producto no encontrado")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProducto(@PathVariable Long id) {
        if (productoRepository.existsById(id)) {
            productoRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
