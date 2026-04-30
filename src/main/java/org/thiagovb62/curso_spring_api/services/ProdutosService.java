package org.thiagovb62.curso_spring_api.services;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.thiagovb62.curso_spring_api.dto.ProdutosDto;
import org.thiagovb62.curso_spring_api.entities.Produto;
import org.thiagovb62.curso_spring_api.repository.ProdutosRepository;

import java.util.List;


@Service
public class ProdutosService {

    private final ProdutosRepository produtosRepository;

    public ProdutosService(ProdutosRepository produtosRepository) {
        this.produtosRepository = produtosRepository;
    }

    public List<ProdutosDto> ListarTodosProdutos(){
        var produtos = produtosRepository.findAll();
        return produtos.stream().map(ProdutosDto::new).toList();
    }

    public ProdutosDto ListarProdutoPorId(Long id){
        var produto = produtosRepository.findById(id);
        if (produto.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Produto não encontrado!");
        }
        return new ProdutosDto(produto.get());
    }

    public ProdutosDto CriarProduto(ProdutosDto produtosDto){
        Produto produto = new Produto(produtosDto);

        produto = produtosRepository.save(produto);

        return new ProdutosDto(produto);
    }

    public  ProdutosDto AtualizarProduto(ProdutosDto produtosDto, Long id){
        var produto = produtosRepository.findById(id);

        if (produto.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Produto não encontrado!");
        }

        Produto produtoAtualizado = produto.get();

        produtoAtualizado.setNome(produtosDto.nome() != null ? produtosDto.nome() : produtoAtualizado.getNome());
        produtoAtualizado.setDescricao(produtosDto.descricao() != null ? produtosDto.descricao() : produtoAtualizado.getDescricao());
        produtoAtualizado.setPreco(produtosDto.preco() != null ? produtosDto.preco() : produtoAtualizado.getPreco());

        produtoAtualizado = produtosRepository.save(produtoAtualizado);
        return new ProdutosDto(produtoAtualizado);
    }

    public void deletarProdutoPorId(Long id) {
        var produto = produtosRepository.findById(id);

        if (produto.isEmpty()) {
            throw new  ResponseStatusException(HttpStatus.NOT_FOUND, "Produto não encontrado!");
        }

        produtosRepository.deleteById(id);
    }
}
