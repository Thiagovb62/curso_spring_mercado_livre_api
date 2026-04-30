package org.thiagovb62.curso_spring_api.dto;

import org.thiagovb62.curso_spring_api.entities.User;

public record ResUserDTO(
        Long id,
        String name,
        String email
) {
        public ResUserDTO(User user) {
            this(user.getId(), user.getName(), user.getEmail());
        }
}
