package com.cvs.tienda.service;


import org.springframework.stereotype.Service;

import com.cvs.tienda.entity.Usuario;
import com.cvs.tienda.repository.UsuarioRepository;

import java.util.List;

@Service
public class UsuarioService {
    private final UsuarioRepository repo;

    public UsuarioService(UsuarioRepository repo) {
        this.repo = repo;
    }

    public List<Usuario> listar() { return repo.findAll(); }
    public Usuario crear(Usuario u) { return repo.save(u); }
    public Usuario buscar(Long id) { return repo.findById(id).orElse(null); }
    public void eliminar(Long id) { repo.deleteById(id); }
}
