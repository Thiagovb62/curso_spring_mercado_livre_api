package org.thiagovb62.curso_spring_api.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "pedidos")
public class Pedido {

    @Id
    private Long id;

    @OneToOne
    Produto produto_id;

    @ManyToOne
    @JoinColumn(name = "carrinho_id") // Especifica a coluna de junção para a relação ManyToOne
    private Carrinho carrinho;

    int quantidade;

    LocalDate data_pedido;
}
