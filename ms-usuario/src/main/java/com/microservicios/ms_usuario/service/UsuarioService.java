package com.microservicios.ms_usuario.service;

import org.springframework.stereotype.Service;
import java.util.List;
import com.microservicios.ms_usuario.model.Usuario;
import com.microservicios.ms_usuario.repository.UsuarioRepository;

@Service
public class UsuarioService {

    private final UsuarioRepository repository;

    public UsuarioService(UsuarioRepository repository) {
        this.repository = repository;
    }

    public List<Usuario> listar(){
        return repository.findAll();
    }

    public Usuario guardar(Usuario usuario){
        return repository.save(usuario);
    }

    public Usuario buscarPorId(Long id){
        return repository.findById(id).orElse(null);
    }
}