package com.gabriel.challenge.erp.service;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.gabriel.challenge.erp.entity.Produto;
import com.gabriel.challenge.erp.repository.ItemPedidoRepository;
import com.gabriel.challenge.erp.repository.ProdutoRepository;

@Service
public class ProdutoService {
    private final ProdutoRepository repository;
    private final ItemPedidoRepository itemPedidoRepository;

    public ProdutoService(ProdutoRepository repository, ItemPedidoRepository itemPedidoRepository) {
        this.repository = repository;
        this.itemPedidoRepository = itemPedidoRepository;
    }

    public Page<Produto> listarProdutos(Pageable pageable) {
        return repository.findAll(pageable);
     }

    public Produto getProdutoById(UUID id) {
        return findProduto(id);
    }

    public Produto criarProduto(Produto produto) {
        return repository.save(produto);
    }

    public Produto atualizarProduto(UUID id, Produto produtoAtualizado) {
        Produto existente = findProduto(id);
        
        existente.setNome(produtoAtualizado.getNome());
        existente.setPreco(produtoAtualizado.getPreco());
        existente.setTipo(produtoAtualizado.getTipo());
        existente.setAtivo(produtoAtualizado.isAtivo());

        return repository.save(existente);
    }

    public void deletarProduto(UUID id) {
        Produto existente = findProduto(id);

        if (itemPedidoRepository.existsByProdutoId(id)) {
            throw new RuntimeException("Produto não pode ser deletado, pois está associado a um item de pedido");
        }

        repository.delete(existente);
    }

    public Produto findProduto(UUID id) {
        return repository.findById(id)
            .orElseThrow(() -> new RuntimeException("Produto não encontrado"));
    }

}
