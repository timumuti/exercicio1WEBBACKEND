package com.example.aula1exerciciofixacao.controlers;

import java.util.ArrayList;

import org.springframework.web.bind.annotation.RestController;

import com.example.aula1exerciciofixacao.models.Produto;


import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;




@RestController
@RequestMapping("/produtos")   // aqui estou declarando para a classe toda esse caminho
public class ProdutoController {
    ArrayList<Produto> produtos = new ArrayList<>();

    @PostMapping("") // poderia adicionar dentro desse parenteses o "/produtos"
    public String inserir(@RequestBody Produto produto ) {
        produtos.add(produto);       
        return "Produto inserido com sucesso";
    }

    @GetMapping("")
    public ArrayList<Produto> listarTodos() {
        return produtos;
    }
    
    
    
}
