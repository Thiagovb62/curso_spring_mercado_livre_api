package org.thiagovb62.curso_spring_api.entities;

import jakarta.persistence.*;
import lombok.*;
import org.thiagovb62.curso_spring_api.dto.ReqUserDTO;

@Getter
@Setter
@AllArgsConstructor // Anotação para gerar um construtor com todos os campos da classe
@NoArgsConstructor // Anotação para gerar um construtor sem argumentos
@Entity // Anotação para indicar que esta classe é uma entidade JPA
@Table (name = "users") // Especifica o nome da tabela no banco de dados
public class User {
    @Id // Anotação para indicar que este campo é a chave primária da tabela
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Anotação para indicar que o valor do ID será gerado automaticamente pelo banco de dados
    private Long id;
    private String name;
    private String email;
    private String password;

    public User(ReqUserDTO reqUserDTO) { // Construtor que recebe um objeto do tipo ReqUserDTO e inicializa os campos da entidade User com os valores correspondentes do DTO
        this.name = reqUserDTO.name();
        this.email = reqUserDTO.email();
        this.password = reqUserDTO.password();
    }
}
