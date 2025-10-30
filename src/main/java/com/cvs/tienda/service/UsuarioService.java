package com.cvs.tienda.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.cvs.tienda.entity.Usuario;
import com.cvs.tienda.repository.UsuarioRepository;

import java.util.List;
import java.util.Optional;
import java.util.function.Supplier;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository repo;

    // Listar todos los usuarios
    public List<Usuario> listarUsuarios() {
        return repo.findAll();
    }

    // Crear un nuevo usuario (validando email único)
    public ResponseEntity<?> crearUsuario(Usuario u) {
        Optional<Usuario> existente = repo.findByEmail(u.getEmail());
        if (existente.isPresent()) {
            return ResponseEntity.badRequest().body("⚠️ El email ya está registrado.");
        }
        Usuario nuevo = repo.save(u);
        return ResponseEntity.ok(nuevo);
    }

    // Buscar por ID
    public ResponseEntity<?> buscarPorId(Long id) {
        return repo.findById(id)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Actualizar usuario
    @SuppressWarnings("unchecked")
	public ResponseEntity<?> actualizarUsuario(Long id, Usuario u) {
        return repo.findById(id)
                .map(usuarioExistente -> {
                    usuarioExistente.setNombre(u.getNombre());
                    usuarioExistente.setEmail(u.getEmail());
                    usuarioExistente.setRol(u.getRol());
                    repo.save(usuarioExistente);
                    return ResponseEntity.ok(usuarioExistente);
                })
                .orElseGet((Supplier<? extends ResponseEntity<Usuario>>) ResponseEntity.status(404).body("Usuario no encontrado."));
    }

    // Eliminar usuario
    public ResponseEntity<?> eliminarUsuario(Long id) {
        if (!repo.existsById(id)) {
            return ResponseEntity.status(404).body("Usuario no encontrado.");
        }
        repo.deleteById(id);
        return ResponseEntity.ok("Usuario eliminado correctamente.");
    }
}
