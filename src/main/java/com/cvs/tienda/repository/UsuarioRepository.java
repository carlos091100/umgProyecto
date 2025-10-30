package com.cvs.tienda.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cvs.tienda.entity.Usuario;

import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    
    // Buscar usuario por email
    Optional<Usuario> findByEmail(String email);
}
