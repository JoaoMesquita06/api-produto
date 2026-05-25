package com.example.demo.controller;

import com.example.demo.model.Produto;
import com.example.demo.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/produto")

public class ProdutoController {
    @Autowired
    private ProdutoRepository repository;


    @PostMapping
    public Produto cadastrar(@RequestBody Produto produto){
        return repository.save(produto);
    }

    @GetMapping
    public List<Produto> listarProdutos(){
        return repository.findAll();
    }

    @PutMapping("/{id}")
    public Produto atualizarProduto (@PathVariable Long id, @RequestBody Produto produtoAtualizado){
        Produto produto = repository.findById(id).orElse(null);

        if (produto != null) {
            produto.setNome(produtoAtualizado.getNome());
            produto.setPreco(produtoAtualizado.getPreco());
            produto.setCategoria(produtoAtualizado.getCategoria());
            return repository.save(produto);
        }

        return null;
    }

    @DeleteMapping("/{id}")
    public String deletarProduto(@PathVariable Long id){
        repository.deleteById(id);
        return "Produto removido com sucesso";
    }
}