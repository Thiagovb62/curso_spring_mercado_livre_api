package org.thiagovb62.curso_spring_api.services;

import org.springframework.stereotype.Service;
import org.thiagovb62.curso_spring_api.dto.ProdutosDto;
import org.thiagovb62.curso_spring_api.repository.ProdutosRepository;

import java.util.List;

@Service
public class ProdutosService {

    private final ProdutosRepository produtosRepository;

    public ProdutosService(ProdutosRepository produtosRepository) {
        this.produtosRepository = produtosRepository;
    }

    public List<ProdutosDto> ListarTodosProdutos(){
        var produtos = produtosRepository.findAll();
        return produtos.stream().map(ProdutosDto::new).toList();
    }
}
