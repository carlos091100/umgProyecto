package com.cvs.tienda.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cvs.tienda.entity.Producto;

import java.util.List;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
    
    // Buscar productos con precio menor o igual a un valor
    List<Producto> findByPrecioLessThanEqual(double precio);
    
    // Buscar productos con nombre que contenga una palabra clave
    List<Producto> findByNombreContainingIgnoreCase(String nombre);
}
