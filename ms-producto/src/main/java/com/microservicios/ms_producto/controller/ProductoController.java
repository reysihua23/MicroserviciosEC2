package com.microservicios.ms_producto.controller;

import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.List;
import com.microservicios.ms_producto.model.Producto;
import com.microservicios.ms_producto.service.ProductoService;

@RestController
@RequestMapping("/productos")
public class ProductoController {

    private final ProductoService service;

    public ProductoController(ProductoService service) {
        this.service = service;
    }

    @GetMapping
    public List<Producto> listar() {
        return service.listar();
    }

    @PostMapping
    public Producto guardar(@RequestBody Producto producto) {
        return service.guardar(producto);
    }

    @GetMapping("/{id}")
    public Producto obtener(@PathVariable Long id) {
        return service.buscarPorId(id);
    }
}