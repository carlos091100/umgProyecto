package com.cvs.tienda.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.cvs.tienda.entity.Pedido;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {}
