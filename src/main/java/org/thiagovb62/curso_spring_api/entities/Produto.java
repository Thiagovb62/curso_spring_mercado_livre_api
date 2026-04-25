package org.thiagovb62.curso_spring_api.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.thiagovb62.curso_spring_api.dto.ProdutosDto;

@Getter
@Setter
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "produtos")
public class Produto {
        @Id
        private Long id;
        private String nome;
        private double preco;
        private String descricao;

}
