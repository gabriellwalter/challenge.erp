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

import com.gabriel.challenge.erp.entity.ItemPedido;
import com.gabriel.challenge.erp.service.ItemPedidoService;


@RestController
@RequestMapping("/itens")
public class ItemPedidoController {
    @Autowired
    private ItemPedidoService itemPedidoService;

    // GET /itens
    @GetMapping
    public Page<ItemPedido> listarItens(Pageable pageable) {
        return itemPedidoService.listarItens(pageable);
    }

    // GET /itens/{id}
    @GetMapping("/{id}")
    public ItemPedido getItemById(@PathVariable UUID id) {
        return itemPedidoService.getItemById(id);    
    }

    // POST /itens
    @PostMapping
    public ItemPedido criarItem(@RequestBody ItemPedido itemPedido) {
        return itemPedidoService.criarItem(itemPedido);
    }

    // PUT /itens/{id}
    @PutMapping("/{id}")
    public ItemPedido atualizarItem(@PathVariable UUID id, @RequestBody ItemPedido itemPedidoAtualizado) {
        return itemPedidoService.atualizarItem(id, itemPedidoAtualizado);
    }

    // DELETE /itens/{id}
    @DeleteMapping("/{id}")
    public void deletarItem(@PathVariable UUID id) {
        itemPedidoService.deleteItem(id);
    }
}

