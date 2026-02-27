package com.microservicios.ms_usuario.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.microservicios.ms_usuario.model.Usuario;

public interface UsuarioRepository
        extends JpaRepository<Usuario, Long> {
}