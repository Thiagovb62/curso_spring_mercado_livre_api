package org.thiagovb62.curso_spring_api.dto;

public record ReqUserDTO(
        String name,
        String email,
        String password
) {
}
