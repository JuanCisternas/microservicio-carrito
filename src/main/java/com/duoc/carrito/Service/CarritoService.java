package com.duoc.carrito.Service;

import com.duoc.carrito.Dto.ProductoDto;
import com.duoc.carrito.Dto.UsuarioDto;
import com.duoc.carrito.Model.CarritoModel;
import com.duoc.carrito.repository.CarritoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class CarritoService {

    @Autowired
    private CarritoRepository repository;

    @Autowired
    private WebClient.Builder webClientBuilder;

    public CarritoModel agregarAlCarrito(Long usuarioId, Long productoId, Integer cantidad, String token) {

        // 1. CONEXIÓN AL MICROSERVICIO DE USUARIOS (Usando tu Token JWT)
        UsuarioDto usuario = webClientBuilder.build()
                .get()
                .uri("http://host.docker.internal:8081/api/usuarios/" + usuarioId)
                .header("Authorization", token) // <-- LE PASAMOS TU JWT REAL A USUARIOS
                .retrieve()
                .bodyToMono(UsuarioDto.class)
                .block();

        if (usuario == null) {
            throw new RuntimeException("Error: El usuario no existe.");
        }

        // 2. CONEXIÓN AL MICROSERVICIO DE PRODUCTOS (Sigue usando Basic Auth fija)
        // Nota: Como Productos usa Basic Auth, este cliente específico necesita esas credenciales fijos.
        // Si no los configuraste en el WebClientConfig global, puedes agregarlo aquí o usar el token si productos también usa JWT.
        ProductoDto producto = webClientBuilder.build()
                .get()
                .uri("http://host.docker.internal:8082/api/productos/" + productoId)
                // Si productos pide Basic Auth, mantienes la línea de abajo. Si pide JWT, usas .header("Authorization", token)
                .headers(headers -> headers.setBasicAuth("sistema_express", "SecretoEcosistema2026"))
                .retrieve()
                .bodyToMono(ProductoDto.class)
                .block();

        // 3. PROCESAR LA UNIÓN Y GUARDAR
        if (producto != null && producto.getStock() >= cantidad) {
            CarritoModel item = new CarritoModel();
            item.setProductoId(producto.getId());
            item.setNombreProducto(producto.getNombre());
            item.setCantidad(cantidad);
            item.setTotal(producto.getPrecio() * cantidad);

            return repository.save(item);
        } else {
            throw new RuntimeException("No se pudo agregar al carrito: Stock insuficiente.");
        }
    }
    }