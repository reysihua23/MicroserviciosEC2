package com.microservicios.ms_ventas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.microservicios.ms_ventas.model.Venta;

public interface VentaRepository extends JpaRepository<Venta, Long> {
}