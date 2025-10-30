package com.cvs.tienda.service;

import com.cvs.tienda.entity.Producto;
import com.cvs.tienda.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.function.Supplier;

@Service
public class ProductoService {

    @Autowired
    private ProductoRepository repo;

    // Listar todos los productos
    public List<Producto> listarProductos() {
        return repo.findAll();
    }

    // Crear producto (evita duplicados por nombre)
    public ResponseEntity<?> crearProducto(Producto p) {
        List<Producto> existentes = repo.findByNombreContainingIgnoreCase(p.getNombre());
        if (!existentes.isEmpty()) {
            return ResponseEntity.badRequest().body("⚠️ Ya existe un producto con un nombre similar.");
        }
        Producto nuevo = repo.save(p);
        return ResponseEntity.ok(nuevo);
    }

    // Buscar producto por ID
    public ResponseEntity<?> buscarPorId(Long id) {
        return repo.findById(id)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.status(404).body("Producto no encontrado."));
    }

    // Actualizar producto
    @SuppressWarnings("unchecked")
	public ResponseEntity<?> actualizarProducto(Long id, Producto p) {
        return repo.findById(id)
                .map(prodExistente -> {
                    prodExistente.setNombre(p.getNombre());
                    prodExistente.setPrecio(p.getPrecio());
                    prodExistente.setStock(p.getStock());
                    repo.save(prodExistente);
                    return ResponseEntity.ok(prodExistente);
                })
                .orElseGet((Supplier<? extends ResponseEntity<Producto>>) ResponseEntity.status(404).body("producto no encontrado."));
    }

    // Eliminar producto
    public ResponseEntity<?> eliminarProducto(Long id) {
        if (!repo.existsById(id)) {
            return ResponseEntity.status(404).body("Producto no encontrado.");
        }
        repo.deleteById(id);
        return ResponseEntity.ok("Producto eliminado correctamente.");
    }
}
