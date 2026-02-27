package com.microservicios.ms_producto.service;

import com.microservicios.ms_producto.model.Producto;
import com.microservicios.ms_producto.repository.ProductoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class ProductoService {

    private final ProductoRepository repository;

    public ProductoService(ProductoRepository repository) {
        this.repository = repository;
    }

    public List<Producto> listar() {
        return repository.findAll();
    }

    public Producto guardar(Producto producto) {
        return repository.save(producto);
    }

    public Producto buscarPorId(Long id) {
        return repository.findById(id).orElse(null);
    }
}
