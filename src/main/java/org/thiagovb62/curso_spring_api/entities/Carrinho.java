package org.thiagovb62.curso_spring_api.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "carrinhos")
public class Carrinho {
    @Id
    private Long id;

    @OneToOne
    @JoinColumn(name = "user_id") // Especifica a coluna de junção para a relação OneToOne
    private User user;

    @OneToMany(mappedBy = "carrinho", cascade = CascadeType.ALL) // Especifica que a relação é mapeada pelo campo "carrinho" na entidade Pedido e define o comportamento de cascata
    private List<Pedido> pedidos;

    private Double total;

}
