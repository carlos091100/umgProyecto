package com.cvs.tienda.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.cvs.tienda.entity.Pedido;
import com.cvs.tienda.repository.PedidoRepository;
import java.util.List;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {
    @Autowired
    private PedidoRepository repo;

    @GetMapping
    public List<Pedido> listar() { return repo.findAll(); }

    @PostMapping
    public Pedido crear(@RequestBody Pedido p) { return repo.save(p); }
}
