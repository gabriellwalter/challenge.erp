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

import com.gabriel.challenge.erp.entity.Produto;
import com.gabriel.challenge.erp.service.ProdutoService;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {
    @Autowired
     private ProdutoService produtoService;

    // GET /produtos 
    @GetMapping
    public Page<Produto> getProdutos(Pageable pageable) {
        return produtoService.listarProdutos(pageable);
    }

    // GET /produtos/{id}
    @GetMapping("/{id}")   
    public Produto getByID(@PathVariable UUID id) {
        return produtoService.getProdutoById(id);
    }

    // POST /produtos
    @PostMapping
    public Produto salvar(@RequestBody Produto produto) {
        return produtoService.criarProduto(produto);
    }

    // PUT /produtos/{id}
    @PutMapping("/{id}")
    public Produto atualizar(@PathVariable UUID id, @RequestBody Produto produtoAtualizado) {
         return produtoService.atualizarProduto(id, produtoAtualizado);
    }

    // DELETE /produtos/{id}
    @DeleteMapping("/{id}")
    public void deletar(@PathVariable UUID id) {
        produtoService.deletarProduto(id);
    }
    
}