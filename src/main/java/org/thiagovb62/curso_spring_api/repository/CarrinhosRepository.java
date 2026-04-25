package org.thiagovb62.curso_spring_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.thiagovb62.curso_spring_api.entities.Carrinho;

public interface CarrinhosRepository extends JpaRepository<Carrinho, Long> {
}
