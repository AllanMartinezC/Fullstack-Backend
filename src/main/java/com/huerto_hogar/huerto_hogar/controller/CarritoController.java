package com.huerto_hogar.huerto_hogar.controller;

import com.huerto_hogar.huerto_hogar.dto.AddToCartRequest;
import com.huerto_hogar.huerto_hogar.model.Carrito;
import com.huerto_hogar.huerto_hogar.services.CarritoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/carrito")
@CrossOrigin(origins = "http://localhost:5173")
public class CarritoController {

    @Autowired
    private CarritoService carritoService;

    @GetMapping
    public Carrito getCarrito(Authentication authentication) {
        return carritoService.obtenerCarrito(authentication.getName());
    }

    @PostMapping("/add")
    public Carrito addToCart(@RequestBody AddToCartRequest request, Authentication authentication) {
        return carritoService.agregarProducto(authentication.getName(), request.getProductoId(), request.getCantidad());
    }

    @DeleteMapping("/remove/{productoId}")
    public Carrito removeFromCart(@PathVariable Long productoId, Authentication authentication) {
        return carritoService.eliminarProducto(authentication.getName(), productoId);
    }
    
    @DeleteMapping("/clear")
    public void clearCart(Authentication authentication) {
        carritoService.vaciarCarrito(authentication.getName());
    }
}