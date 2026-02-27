package com.microservicios.ms_ventas.controller;

import org.springframework.web.bind.annotation.*;
import com.microservicios.ms_ventas.model.*;
import com.microservicios.ms_ventas.service.VentaService;
import java.util.List;

@RestController
@RequestMapping("/ventas")
public class VentaController {

    private final VentaService service;

    public VentaController(VentaService service) {
        this.service = service;
    }

    @PostMapping
    public Venta crearVenta(@RequestBody Venta venta) {
        return service.guardarVenta(venta);
    }

    @GetMapping
    public List<Venta> listarVentas() {
        return service.listarVentas();
    }

    @GetMapping("/usuario/{id}")
    public Usuario obtenerUsuario(@PathVariable Long id) {
        return service.obtenerUsuario(id);
    }

    @GetMapping("/producto/{id}")
    public Producto obtenerProducto(@PathVariable Long id) {
        return service.obtenerProducto(id);
    }
}