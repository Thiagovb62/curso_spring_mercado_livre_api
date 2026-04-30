package org.thiagovb62.curso_spring_api.controller;


import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.thiagovb62.curso_spring_api.dto.ProdutosDto;
import org.thiagovb62.curso_spring_api.services.ProdutosService;

import java.util.List;

@RestController
@RequestMapping("/produtos")
@Tag(name = "Produtos")
public class ProdutosController {

    private final ProdutosService produtosService;

    public ProdutosController(ProdutosService produtosService) {
        this.produtosService = produtosService;
    }

    @GetMapping(name = "listarTodosProdutos", value = "/all")
    @Operation(summary = "Listar todos os produtos", description = "Retorna uma lista com todos os produtos cadastrados")
    @ApiResponse(responseCode = "200", description = "Lista de produtos retornada com sucesso")
    public ResponseEntity<List<ProdutosDto>> listarTodosProdutos(){
        var produtos = produtosService.ListarTodosProdutos();
        return ResponseEntity.ok(produtos);
    }

    @GetMapping(name = "Listar Produto por ID", value = "/{id}")
    @Operation(summary = "Buscar produto por ID", description = "Retorna um produto específico pelo seu ID")
    @ApiResponse(responseCode = "200", description = "Produto encontrado")
    @ApiResponse(responseCode = "404", description = "Produto não encontrado")
    public ResponseEntity<ProdutosDto> listarProdutoPorId(@PathVariable Long id){
        var produto = produtosService.ListarProdutoPorId(id);
        return ResponseEntity.ok(produto);
    }

    @PostMapping(name = "Criar Produto", value = "/create")
    @Operation(summary = "Criar um novo produto", description = "Cria um novo produto no banco de dados")
    @ApiResponse(responseCode = "200", description = "Produto criado com sucesso")
    public ResponseEntity<ProdutosDto> criarProduto(@RequestBody ProdutosDto produtosDto){
        var produto = produtosService.CriarProduto(produtosDto);
        return ResponseEntity.ok(produto);
    }

    @PutMapping(name = "Atualizar Produto por ID", value = "/{id}")
    @Operation(summary = "Atualizar um produto", description = "Atualiza um produto específico pelo seu ID")
    @ApiResponse(responseCode = "200", description = "Produto atualizado com sucesso")
    @ApiResponse(responseCode = "404", description = "Produto não encontrado")
    public ResponseEntity<ProdutosDto> atualizarProdutoPorId(@PathVariable Long id,@RequestBody ProdutosDto produtosDto){
        var produto = produtosService.AtualizarProduto(produtosDto, id);
        return ResponseEntity.ok(produto);
    }

    @DeleteMapping(name = "Deletar Produto por ID", value = "/{id}")
    @Operation(summary = "Deletar um produto", description = "Deleta um produto específico pelo seu ID")
    @ApiResponse(responseCode = "204", description = "Produto deletado com sucesso")
    @ApiResponse(responseCode = "404", description = "Produto não encontrado")
    public ResponseEntity<Void> deletarProdutoPorId(@PathVariable Long id) {
        produtosService.deletarProdutoPorId(id);
        return ResponseEntity.noContent().build();
    }
}
