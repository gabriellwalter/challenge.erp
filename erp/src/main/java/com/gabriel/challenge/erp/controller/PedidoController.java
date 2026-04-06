package com.gabriel.challenge.erp.controller;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gabriel.challenge.erp.entity.Pedido;
import com.gabriel.challenge.erp.service.PedidoService;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {
    @Autowired
    private PedidoService pedidoService;


    @GetMapping
    public Page<Pedido> listarPedidos(Pageable pageable) {
        return pedidoService.listarPedidos(pageable);
    }

    // Get /pedidos/{id} 
    @GetMapping("/{id}")
    public Pedido getPedidoById(@PathVariable UUID id) {
        return pedidoService.getPedidoById(id);
    }

    // POST / pedidos
    @PostMapping
    public Pedido criarPedido(@RequestBody Pedido pedido) {
        return pedidoService.criarPedido(pedido);
    }

    // POST /pedidos/{id}/desconto
    @PostMapping("/{id}/desconto")
    public Pedido aplicarDesconto(@PathVariable UUID id, @RequestBody double percentualDesconto) {
        return pedidoService.aplicarDesconto(id, percentualDesconto);
    }
    
    // PUT /pedidos/{id}
    @PutMapping("/{id}")
    public Pedido atualizarPedido(@PathVariable UUID id, @RequestBody Pedido pedidoAtualizado) {
        return pedidoService.atualizarPedido(id, pedidoAtualizado);
    }

    // DELETE /pedidos/{id}
    @DeleteMapping("/{id}")
    public void deletarPedido(@PathVariable UUID id) {
        pedidoService.deletarPedido(id);
    }
}
