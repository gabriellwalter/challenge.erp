package com.gabriel.challenge.erp.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.when;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.gabriel.challenge.erp.entity.ItemPedido;
import com.gabriel.challenge.erp.entity.Pedido;
import com.gabriel.challenge.erp.entity.Produto;
import com.gabriel.challenge.erp.entity.StatusPedido;
import com.gabriel.challenge.erp.entity.TipoProduto;
import com.gabriel.challenge.erp.repository.ItemPedidoRepository;
import com.gabriel.challenge.erp.repository.PedidoRepository;

public class PedidoServiceTest {

	@Mock
	private PedidoRepository pedidoRepository;
	@Mock
	private ItemPedidoRepository itemPedidoRepository;

	@InjectMocks
	private PedidoService pedidoService;

	@BeforeEach
	void setUp() {
		MockitoAnnotations.openMocks(this);
	}

	@Test
	void aplicarDesconto_pedidoAberto_produtoRecebeDesconto() {
		UUID pedidoId = UUID.randomUUID();
		Pedido pedido = new Pedido();
		pedido.setStatus(StatusPedido.ABERTO);
		Produto produto = new Produto();
		produto.setTipo(TipoProduto.PRODUTO);
		ItemPedido item = new ItemPedido();
		item.setProduto(produto);
		item.setPrecoUnitario(100.0);
		List<ItemPedido> itens = Arrays.asList(item);
		when(pedidoRepository.findById(pedidoId)).thenReturn(Optional.of(pedido));
		when(itemPedidoRepository.findByPedidoId(pedidoId)).thenReturn(itens);
		when(pedidoRepository.save(pedido)).thenReturn(pedido);
		Pedido result = pedidoService.aplicarDesconto(pedidoId, 10.0);
		assertEquals(90.0, item.getPrecoUnitario());
		assertEquals(10.0, result.getDesconto());
	}

	@Test
	void aplicarDesconto_pedidoFechado_lancaExcecao() {
		UUID pedidoId = UUID.randomUUID();
		Pedido pedido = new Pedido();
		pedido.setStatus(StatusPedido.FECHADO);
		when(pedidoRepository.findById(pedidoId)).thenReturn(Optional.of(pedido));
		Exception ex = assertThrows(RuntimeException.class, () -> pedidoService.aplicarDesconto(pedidoId, 10.0));
		assertTrue(ex.getMessage().contains("Desconto não pode ser aplicado"));
	}

	@Test
	void aplicarDesconto_percentualInvalido_lancaExcecao() {
		UUID pedidoId = UUID.randomUUID();
		Pedido pedido = new Pedido();
		pedido.setStatus(StatusPedido.ABERTO);
		when(pedidoRepository.findById(pedidoId)).thenReturn(Optional.of(pedido));
		Exception ex = assertThrows(RuntimeException.class, () -> pedidoService.aplicarDesconto(pedidoId, 200.0));
		assertTrue(ex.getMessage().contains("Percentual de desconto"));
	}

	@Test
	void getPedidoById_existente() {
		UUID id = UUID.randomUUID();
		Pedido pedido = new Pedido();
		when(pedidoRepository.findById(id)).thenReturn(Optional.of(pedido));
		Pedido result = pedidoService.getPedidoById(id);
		assertNotNull(result);
	}

	@Test
	void getPedidoById_naoExistente() {
		UUID id = UUID.randomUUID();
		when(pedidoRepository.findById(id)).thenReturn(Optional.empty());
		Exception ex = assertThrows(RuntimeException.class, () -> pedidoService.getPedidoById(id));
		assertTrue(ex.getMessage().contains("Pedido não encontrado"));
	}
}
