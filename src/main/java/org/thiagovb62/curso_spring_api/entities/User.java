package org.thiagovb62.curso_spring_api.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor // Anotação para gerar um construtor com todos os campos da classe
@NoArgsConstructor // Anotação para gerar um construtor sem argumentos
@Entity // Anotação para indicar que esta classe é uma entidade JPA
@Table (name = "users") // Especifica o nome da tabela no banco de dados
public class User {
    @Id // Anotação para indicar que este campo é a chave primária da tabela
    private Long id;
    private String name;
    private String email;
    private String password;
}
