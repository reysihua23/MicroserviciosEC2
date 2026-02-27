package com.microservicios.ms_ventas.model;

import lombok.Data;

@Data
public class Producto {
    private Long id;
    private String nombre;
    private double precio;
}
