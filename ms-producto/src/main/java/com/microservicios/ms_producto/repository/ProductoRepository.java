package com.microservicios.ms_producto.repository;

import com.microservicios.ms_producto.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepository
        extends JpaRepository<Producto, Long> {
}
