package com.cvs.tienda.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.cvs.tienda.entity.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {}
