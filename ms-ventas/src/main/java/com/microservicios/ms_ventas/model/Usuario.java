package com.microservicios.ms_ventas.model;

import lombok.Data;

@Data
public class Usuario {
    private Long id;
    private String nombre;
    private String email;
}