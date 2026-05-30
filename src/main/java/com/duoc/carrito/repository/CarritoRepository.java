package com.duoc.carrito.repository;

import com.duoc.carrito.Model.CarritoModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface CarritoRepository  extends JpaRepository <CarritoModel,Long> {
}
