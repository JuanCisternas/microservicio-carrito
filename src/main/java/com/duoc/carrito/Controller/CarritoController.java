package com.duoc.carrito.Controller;


import com.duoc.carrito.Model.CarritoModel;
import com.duoc.carrito.Service.CarritoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/carrito")
public class CarritoController {

    @Autowired
    private CarritoService service;

    @PostMapping("/agregar")
    public CarritoModel agregar(
            @RequestParam Long usuarioId,
            @RequestParam Long productoId,
            @RequestParam Integer cantidad,
            @RequestHeader("Authorization") String token) { // <-- CAPTURAMOS EL TOKEN JWT AQUÍ

        return service.agregarAlCarrito(usuarioId, productoId, cantidad, token);
    }
}