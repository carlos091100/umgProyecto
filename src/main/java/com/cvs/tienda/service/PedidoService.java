package com.cvs.tienda.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.cvs.tienda.entity.Pedido;
import com.cvs.tienda.entity.Producto;
import com.cvs.tienda.entity.Usuario;
import com.cvs.tienda.repository.PedidoRepository;
import com.cvs.tienda.repository.ProductoRepository;
import com.cvs.tienda.repository.UsuarioRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class PedidoService {

    @Autowired
    private PedidoRepository pedidoRepo;

    @Autowired
    private UsuarioRepository usuarioRepo;

    @Autowired
    private ProductoRepository productoRepo;

    // Listar todos los pedidos
    public List<Pedido> listarPedidos() {
        return pedidoRepo.findAll();
    }

    // Crear pedido asignando usuario y productos
    public ResponseEntity<?> crearPedido(Pedido pedido) {
        if (pedido.getUsuario() == null || pedido.getUsuario().getId() == null) {
            return ResponseEntity.badRequest().body("Debe especificar el usuario del pedido.");
        }

        Optional<Usuario> usuarioOpt = usuarioRepo.findById(pedido.getUsuario().getId());
        if (usuarioOpt.isEmpty()) {
            return ResponseEntity.status(404).body("Usuario no encontrado.");
        }

        // Validar y calcular total del pedido
        double total = 0;
        for (Producto prod : pedido.getProductos()) {
            Optional<Producto> productoOpt = productoRepo.findById(prod.getId());
            if (productoOpt.isEmpty()) {
                return ResponseEntity.status(404).body("Producto con ID " + prod.getId() + " no encontrado.");
            }
            total += productoOpt.get().getPrecio();
        }

        pedido.setUsuario(usuarioOpt.get());
        pedido.setFecha(LocalDate.now());
        pedido.setTotal(total);

        Pedido nuevo = pedidoRepo.save(pedido);
        return ResponseEntity.ok(nuevo);
    }

    // Buscar pedido por ID
    public ResponseEntity<?> buscarPorId(Long id) {
        return pedidoRepo.findById(id)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(404).body("Pedido no encontrado."));
    }

    // Eliminar pedido
    public ResponseEntity<?> eliminarPedido(Long id) {
        if (!pedidoRepo.existsById(id)) {
            return ResponseEntity.status(404).body("Pedido no encontrado.");
        }
        pedidoRepo.deleteById(id);
        return ResponseEntity.ok("Pedido eliminado correctamente.");
    }
}
