package com.cvs.tienda.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.cvs.tienda.entity.Producto;
import com.cvs.tienda.repository.ProductoRepository;

import java.util.List;

@RestController
@RequestMapping("/productos")
public class ProductoController {
    @Autowired
    private ProductoRepository repo;

    @GetMapping
    public List<Producto> listar() { return repo.findAll(); }

    @PostMapping
    public Producto crear(@RequestBody Producto p) { return repo.save(p); }

    @PutMapping("/{id}")
    public ResponseEntity<Producto> actualizar(@PathVariable Long id, @RequestBody Producto p) {
        return repo.findById(id)
                .map(prod -> {
                    prod.setNombre(p.getNombre());
                    prod.setPrecio(p.getPrecio());
                    prod.setStock(p.getStock());
                    return ResponseEntity.ok(repo.save(prod));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (!repo.existsById(id)) return ResponseEntity.notFound().build();
        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
