package com.cvs.tienda.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.cvs.tienda.entity.Producto;

public interface ProductoRepository extends JpaRepository<Producto, Long> {}
