package com.cvs.tienda.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cvs.tienda.entity.Pedido;
import com.cvs.tienda.entity.Usuario;

import java.util.List;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
    
    // Listar pedidos de un usuario específico
    List<Pedido> findByUsuario(Usuario usuario);
}
