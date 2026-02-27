package com.microservicios.ms_ventas.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import com.microservicios.ms_ventas.model.*;
import com.microservicios.ms_ventas.repository.VentaRepository;
import java.util.List;

@Service
public class VentaService {

    private final VentaRepository ventaRepository;
    private final RestTemplate restTemplate = new RestTemplate();

    public VentaService(VentaRepository ventaRepository) {
        this.ventaRepository = ventaRepository;
    }

    public Venta guardarVenta(Venta venta) {
        return ventaRepository.save(venta);
    }

    public List<Venta> listarVentas() {
        return ventaRepository.findAll();
    }

    public Usuario obtenerUsuario(Long id) {
        return restTemplate.getForObject("http://localhost:8081/usuarios/" + id, Usuario.class);
    }

    public Producto obtenerProducto(Long id) {
        return restTemplate.getForObject("http://localhost:8082/productos/" + id, Producto.class);
    }
}