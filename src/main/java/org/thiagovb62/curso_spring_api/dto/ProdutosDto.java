package org.thiagovb62.curso_spring_api.dto;

import org.thiagovb62.curso_spring_api.entities.Produto;

public record ProdutosDto(
        String nome,
        String descricao,
        Double preco
) {
    public ProdutosDto(Produto produto) {
        this(produto.getNome(), produto.getDescricao(), produto.getPreco());
    }
}
