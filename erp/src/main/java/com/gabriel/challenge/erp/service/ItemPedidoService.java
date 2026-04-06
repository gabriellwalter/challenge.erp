package com.gabriel.challenge.erp.service;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.gabriel.challenge.erp.entity.ItemPedido;
import com.gabriel.challenge.erp.entity.Produto;
import com.gabriel.challenge.erp.repository.ItemPedidoRepository;
import com.gabriel.challenge.erp.repository.ProdutoRepository;

@Service
public class ItemPedidoService {
    @Autowired
    private ItemPedidoRepository itemPedidoRepository;
    
    @Autowired
    private ProdutoRepository produtoRepository;

    public ItemPedido criarItem(ItemPedido itemPedido) {
        // Busca o produto completo do banco para validar
        Produto produto = produtoRepository.findById(itemPedido.getProduto().getId())
            .orElseThrow(() -> new RuntimeException("Produto não encontrado"));
        
        if (!produto.isAtivo()) {
            throw new RuntimeException("Produto inativo não pode ser adicionado ao pedido");
        }
        
        // Associa o produto completo ao item
        itemPedido.setProduto(produto);
        return itemPedidoRepository.save(itemPedido);
    }

    public Page<ItemPedido> listarItens(Pageable pageable) {
        return itemPedidoRepository.findAll(pageable);
      }

    public ItemPedido getItemById(UUID id) {
        return findItemPedido(id);
    }

    public void deleteItem(UUID id) {
        ItemPedido itemPedido = findItemPedido(id);
        itemPedidoRepository.delete(itemPedido);
    }

    public ItemPedido atualizarItem(UUID id, ItemPedido itemPedidoAtualizado) {
        ItemPedido existente = findItemPedido(id);

        // Busca o produto completo do banco para validar
        Produto produto = produtoRepository.findById(itemPedidoAtualizado.getProduto().getId())
            .orElseThrow(() -> new RuntimeException("Produto não encontrado"));
        
        if (!produto.isAtivo()) {
            throw new RuntimeException("Produto inativo não pode ser adicionado ao pedido");
        }

        existente.setProduto(produto);
        existente.setQuantidade(itemPedidoAtualizado.getQuantidade());
        existente.setPrecoUnitario(itemPedidoAtualizado.getPrecoUnitario());

        return itemPedidoRepository.save(existente);
    }

    public ItemPedido findItemPedido(UUID id) {
        return itemPedidoRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Item do Pedido não encontrado"));
    }
}