package com.gabriel.challenge.erp.service;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.gabriel.challenge.erp.entity.ItemPedido;
import com.gabriel.challenge.erp.entity.Pedido;
import com.gabriel.challenge.erp.entity.StatusPedido;
import com.gabriel.challenge.erp.entity.TipoProduto;
import com.gabriel.challenge.erp.repository.ItemPedidoRepository;
import com.gabriel.challenge.erp.repository.PedidoRepository;

@Service
public class PedidoService {
    @Autowired
    private PedidoRepository pedidoRepository;
    
    @Autowired
    private ItemPedidoRepository itemPedidoRepository;

    public Pedido aplicarDesconto(UUID pedidoId, double percentualDesconto) {
        Pedido pedido = findPedido(pedidoId);

        if (pedido.getStatus() != StatusPedido.ABERTO) {
            throw new RuntimeException("Desconto não pode ser aplicado para pedidos que não estão ABERTO");
        }

        if (percentualDesconto < 0 || percentualDesconto > 100) {
            throw new RuntimeException("Percentual de desconto deve ser entre 0 e 100");
        }

        // Busca os itens do pedido via repository
        List<ItemPedido> itens = itemPedidoRepository.findByPedidoId(pedidoId);
        
        itens.forEach(item -> {
            if (item.getProduto().getTipo() == TipoProduto.PRODUTO) {
                double desconto = percentualDesconto / 100;
                double precoFinal = item.getPrecoUnitario() * (1 - desconto);
                item.setPrecoUnitario(precoFinal);
                itemPedidoRepository.save(item);
            }
        });

        pedido.setDesconto(percentualDesconto);

        return pedidoRepository.save(pedido);
    }

    public Page<Pedido> listarPedidos(Pageable pageable) {
        return pedidoRepository.findAll(pageable);
    }

    public Pedido getPedidoById(UUID id) {
        return findPedido(id);
    }

    public Pedido criarPedido(Pedido pedido) {
        return pedidoRepository.save(pedido);
    }

    public Pedido atualizarPedido(UUID id, Pedido pedidoAtualizado) {
        Pedido existente = findPedido(id);

        existente.setStatus(pedidoAtualizado.getStatus());
        existente.setDesconto(pedidoAtualizado.getDesconto());

        return pedidoRepository.save(existente);
    }

    public void deletarPedido(UUID id) {
        Pedido existente = findPedido(id);
        pedidoRepository.delete(existente);
    }

    public Pedido findPedido(UUID id) {
        return pedidoRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Pedido não encontrado"));
    }
}
