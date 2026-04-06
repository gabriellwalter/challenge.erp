package com.gabriel.challenge.erp.service;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.UUID;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.gabriel.challenge.erp.entity.Produto;
import com.gabriel.challenge.erp.repository.ItemPedidoRepository;
import com.gabriel.challenge.erp.repository.ProdutoRepository;

public class ProdutoServiceTest {

    @Mock
    private ProdutoRepository produtoRepository;

    @Mock
    private ItemPedidoRepository itemPedidoRepository;

    @InjectMocks
    private ProdutoService produtoService;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }
    
    @Test
    void testCriarProduto() {
        Produto produto = new Produto();
        produto.setNome("Notebook");
        when(produtoRepository.save(produto)).thenReturn(produto);
        Produto salvo = produtoService.criarProduto(produto);
        assertNotNull(salvo);
        verify(produtoRepository, times(1)).save(produto);
    }

    @Test
    void testGetProdutoById() {
        UUID id = UUID.randomUUID();
        Produto produto = new Produto();
        when(produtoRepository.findById(id)).thenReturn(java.util.Optional.of(produto));
        Produto result = produtoService.getProdutoById(id);
        assertNotNull(result);
        verify(produtoRepository, times(1)).findById(id);
    }

    @Test
    void testAtualizarProduto() {
        UUID id = UUID.randomUUID();
        Produto existente = new Produto();
        existente.setNome("Antigo");
        Produto atualizado = new Produto();
        atualizado.setNome("Novo");
        atualizado.setPreco(100.00);
        atualizado.setTipo(com.gabriel.challenge.erp.entity.TipoProduto.PRODUTO);
        atualizado.setAtivo(true);
        when(produtoRepository.findById(id)).thenReturn(java.util.Optional.of(existente));
        when(produtoRepository.save(existente)).thenReturn(existente);
        Produto result = produtoService.atualizarProduto(id, atualizado);
        assertEquals("Novo", result.getNome());
        verify(produtoRepository, times(1)).save(existente);
    }

    @Test
    void testDeletarProduto_produtoVinculado() {
        UUID id = UUID.randomUUID();
        Produto produto = new Produto();
        when(produtoRepository.findById(id)).thenReturn(java.util.Optional.of(produto));
        when(itemPedidoRepository.existsByProdutoId(id)).thenReturn(true);
        Exception ex = assertThrows(RuntimeException.class, () -> produtoService.deletarProduto(id));
        assertTrue(ex.getMessage().contains("não pode ser deletado"));
    }

    @Test
    void testDeletarProduto_produtoNaoVinculado() {
        UUID id = UUID.randomUUID();
        Produto produto = new Produto();
        when(produtoRepository.findById(id)).thenReturn(java.util.Optional.of(produto));
        when(itemPedidoRepository.existsByProdutoId(id)).thenReturn(false);
        assertDoesNotThrow(() -> produtoService.deletarProduto(id));
        verify(produtoRepository, times(1)).delete(produto);
    }
}
