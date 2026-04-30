package org.thiagovb62.curso_spring_api.entities;

import jakarta.persistence.*;
import lombok.*;
import org.thiagovb62.curso_spring_api.dto.ProdutosDto;

@Getter
@Setter
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "produtos")
@Builder
public class Produto {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        private String nome;
        private double preco;
        private String descricao;


        public Produto(ProdutosDto produtosDto) {
                this.nome = produtosDto.nome();
                this.preco = produtosDto.preco();
                this.descricao = produtosDto.descricao();
        }
}
