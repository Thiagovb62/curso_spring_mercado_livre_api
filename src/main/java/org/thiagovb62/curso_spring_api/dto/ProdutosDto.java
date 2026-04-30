package org.thiagovb62.curso_spring_api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import org.thiagovb62.curso_spring_api.entities.Produto;

@Schema(name = "ProdutosDto", description = "DTO para representar um Produto")
public record ProdutosDto(
        @Schema(description = "ID do produto", example = "1")
        Long id,
        @Schema(description = "Nome do produto", example = "Mouse Gamer")
        String nome,
        @Schema(description = "Descrição do produto", example = "Mouse RGB com 12000 DPI")
        String descricao,
        @Schema(description = "Preço do produto", example = "129.90")
        Double preco
) {
    public ProdutosDto(Produto produto) {
        this(produto.getId(),produto.getNome(), produto.getDescricao(), produto.getPreco());
    }
}
