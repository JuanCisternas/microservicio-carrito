package com.duoc.carrito.Model;


import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name ="carrito_items")
public class CarritoModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long ProductoId;
    private String nombreProducto;
    private Integer cantidad;
    private Double total;

}
