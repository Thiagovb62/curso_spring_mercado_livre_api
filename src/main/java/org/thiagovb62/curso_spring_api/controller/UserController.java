package org.thiagovb62.curso_spring_api.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.thiagovb62.curso_spring_api.dto.ReqUserDTO;
import org.thiagovb62.curso_spring_api.dto.ResUserDTO;
import org.thiagovb62.curso_spring_api.services.UserService;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.util.List;

import static org.springframework.data.projection.EntityProjection.ProjectionType.DTO;

@RestController
@RequestMapping("/users")
@Tag(name = "Users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping(name = "listarTodosUsuarios", value = "/all")
    @Operation(summary = "Listar todos os usuários", description = "Retorna uma lista com todos os usuários cadastrados")
    @ApiResponse(responseCode = "200", description = "Lista de usuários retornada com sucesso")
    public ResponseEntity<List<ResUserDTO>> listarTodosUsuarios(){
        var users = userService.findAllUsers();
        return ResponseEntity.ok(users);
    }

    @GetMapping(name = "Listar Usuario por ID", value = "/{id}")
    @Operation(summary = "Buscar usuário por ID", description = "Retorna um usuário específico pelo seu ID")
    @ApiResponse(responseCode = "200", description = "Usuário encontrado")
    @ApiResponse(responseCode = "404", description = "Usuário não encontrado")
    public ResponseEntity<ResUserDTO> listarUsuarioPorId(@PathVariable Long id){
        var user = userService.findUserById(id);
        return ResponseEntity.ok(user);
    }

    @PostMapping(name = "Criar Usuario", value = "/create")
    @Operation(summary = "Criar um novo usuário", description = "Cria um novo usuário no banco de dados")
    @ApiResponse(responseCode = "200", description = "Usuário criado com sucesso")
    public ResponseEntity<ResUserDTO> criarUsuario(@RequestBody ReqUserDTO reqUserDTO){
        var user = userService.createUser(reqUserDTO);
        return ResponseEntity.ok(user);
    }

    @PutMapping(name = "Atualizar Usuario por ID", value = "/{id}")
    @Operation(summary = "Atualizar um usuário", description = "Atualiza um usuário específico pelo seu ID")
    @ApiResponse(responseCode = "200", description = "Usuário atualizado com sucesso")
    @ApiResponse(responseCode = "404", description = "Usuário não encontrado")
    public ResponseEntity<ResUserDTO> atualizarUsuarioPorId(@RequestBody ReqUserDTO reqUserDTO, @PathVariable Long id){
        var user = userService.updateUser(reqUserDTO, id);
        return ResponseEntity.ok(user);
    }


    @DeleteMapping(name = "Deletar Usuario por ID", value = "/{id}")
    @Operation(summary = "Deletar um usuário", description = "Deleta um usuário específico pelo seu ID")
    @ApiResponse(responseCode = "204", description = "Usuário deletado com sucesso")
    public ResponseEntity<Void> deletarUsuarioPorId(@PathVariable Long id) {
        userService.deleteUserById(id);
        return ResponseEntity.noContent().build();
    }

}
