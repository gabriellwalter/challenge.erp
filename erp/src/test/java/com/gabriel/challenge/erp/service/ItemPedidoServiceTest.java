package com.gabriel.challenge.erp.service;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;
import java.util.UUID;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.gabriel.challenge.erp.entity.ItemPedido;
import com.gabriel.challenge.erp.entity.Produto;
import com.gabriel.challenge.erp.repository.ItemPedidoRepository;
import com.gabriel.challenge.erp.repository.ProdutoRepository;

public class ItemPedidoServiceTest {

	@Mock
	private ItemPedidoRepository itemPedidoRepository;
	@Mock
	private ProdutoRepository produtoRepository;

	@InjectMocks
	private ItemPedidoService itemPedidoService;

	@BeforeEach
	void setUp() {
		MockitoAnnotations.openMocks(this);
	}

	@Test
	void criarItem_produtoAtivo_sucesso() {
		Produto produto = new Produto();
		produto.setId(UUID.randomUUID());
		produto.setAtivo(true);
		ItemPedido item = new ItemPedido();
		item.setProduto(produto);
		when(produtoRepository.findById(produto.getId())).thenReturn(Optional.of(produto));
		when(itemPedidoRepository.save(item)).thenReturn(item);
		ItemPedido salvo = itemPedidoService.criarItem(item);
		assertNotNull(salvo);
		verify(itemPedidoRepository, times(1)).save(item);
	}

	@Test
	void criarItem_produtoInativo_lancaExcecao() {
		Produto produto = new Produto();
		produto.setId(UUID.randomUUID());
		produto.setAtivo(false);
		ItemPedido item = new ItemPedido();
		item.setProduto(produto);
		when(produtoRepository.findById(produto.getId())).thenReturn(Optional.of(produto));
		Exception ex = assertThrows(RuntimeException.class, () -> itemPedidoService.criarItem(item));
		assertTrue(ex.getMessage().contains("Produto inativo"));
	}

	@Test
	void getItemById_existente() {
		UUID id = UUID.randomUUID();
		ItemPedido item = new ItemPedido();
		when(itemPedidoRepository.findById(id)).thenReturn(Optional.of(item));
		ItemPedido result = itemPedidoService.getItemById(id);
		assertNotNull(result);
	}

	@Test
	void getItemById_naoExistente() {
		UUID id = UUID.randomUUID();
		when(itemPedidoRepository.findById(id)).thenReturn(Optional.empty());
		Exception ex = assertThrows(RuntimeException.class, () -> itemPedidoService.getItemById(id));
		assertTrue(ex.getMessage().contains("Item do Pedido não encontrado"));
	}
}
