package com.gabriel.challenge.erp.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gabriel.challenge.erp.entity.ItemPedido;

public interface ItemPedidoRepository extends JpaRepository<ItemPedido, UUID> {
    Boolean existsByProdutoId(UUID produtoId);
    List<ItemPedido> findByPedidoId(UUID pedidoId);
}
