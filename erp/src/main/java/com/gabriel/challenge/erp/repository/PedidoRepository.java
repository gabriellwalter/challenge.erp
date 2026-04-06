package com.gabriel.challenge.erp.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gabriel.challenge.erp.entity.Pedido;

public interface PedidoRepository extends JpaRepository<Pedido, UUID> {
    
}
