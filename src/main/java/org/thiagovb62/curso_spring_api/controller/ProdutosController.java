package org.thiagovb62.curso_spring_api.controller;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.thiagovb62.curso_spring_api.dto.ProdutosDto;
import org.thiagovb62.curso_spring_api.services.ProdutosService;

import java.util.List;

@RestController
@RequestMapping("/produtos")
public class ProdutosController {

    private final ProdutosService produtosService;

    public ProdutosController(ProdutosService produtosService) {
        this.produtosService = produtosService;
    }

    @GetMapping(name = "listarTodosProdutos", value = "/all")
    public ResponseEntity<List<ProdutosDto>> listarTodosProdutos(){
        var produtos = produtosService.ListarTodosProdutos();
        return ResponseEntity.ok(produtos);
    }
}
