package com.huerto_hogar.huerto_hogar.services;

import com.huerto_hogar.huerto_hogar.model.Carrito;
import com.huerto_hogar.huerto_hogar.model.ItemCarrito;
import com.huerto_hogar.huerto_hogar.model.Producto;
import com.huerto_hogar.huerto_hogar.model.Usuario;
import com.huerto_hogar.huerto_hogar.repository.CarritoRepository;
import com.huerto_hogar.huerto_hogar.repository.ProductoRepository;
import com.huerto_hogar.huerto_hogar.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class CarritoService {

    @Autowired
    private CarritoRepository carritoRepository;
    @Autowired
    private UsuarioRepository usuarioRepository;
    @Autowired
    private ProductoRepository productoRepository;

    public Carrito obtenerCarrito(String email) {
        return carritoRepository.findByUsuarioEmail(email)
                .orElseGet(() -> crearCarrito(email));
    }

    private Carrito crearCarrito(String email) {
        Usuario usuario = usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        Carrito carrito = new Carrito();
        carrito.setUsuario(usuario);
        return carritoRepository.save(carrito);
    }

    @Transactional
    public Carrito agregarProducto(String email, Long productoId, Integer cantidad) {
        Carrito carrito = obtenerCarrito(email);
        Producto producto = productoRepository.findById(productoId)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

        Optional<ItemCarrito> itemExistente = carrito.getItems().stream()
                .filter(item -> item.getProducto().getId().equals(productoId))
                .findFirst();

        if (itemExistente.isPresent()) {
            itemExistente.get().setCantidad(itemExistente.get().getCantidad() + cantidad);
        } else {
            // Si no, creamos un nuevo item
            ItemCarrito item = new ItemCarrito();
            item.setProducto(producto);
            item.setCantidad(cantidad);
            item.setCarrito(carrito);
            carrito.getItems().add(item);
        }

        return carritoRepository.save(carrito);
    }

    @Transactional
    public Carrito eliminarProducto(String email, Long productoId) {
        Carrito carrito = obtenerCarrito(email);
        carrito.getItems().removeIf(item -> item.getProducto().getId().equals(productoId));
        return carritoRepository.save(carrito);
    }
    
    @Transactional
    public void vaciarCarrito(String email) {
        Carrito carrito = obtenerCarrito(email);
        carrito.getItems().clear();
        carritoRepository.save(carrito);
    }
}