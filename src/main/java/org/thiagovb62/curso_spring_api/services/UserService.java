package org.thiagovb62.curso_spring_api.services;

import jakarta.transaction.Transactional;
import org.apache.coyote.Response;
import org.springframework.boot.webmvc.autoconfigure.WebMvcProperties;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.thiagovb62.curso_spring_api.dto.ReqUserDTO;
import org.thiagovb62.curso_spring_api.dto.ResUserDTO;
import org.thiagovb62.curso_spring_api.entities.User;
import org.thiagovb62.curso_spring_api.repository.UserRepository;

import java.util.List;


@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public ResUserDTO findUserById(Long id) {
        var user = userRepository.findById(id);
        if (user.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuário não encontrado!");
        }
        return new ResUserDTO(user.get());
    }

    public List<ResUserDTO> findAllUsers() {
        var users = userRepository.findAll();
        return users.stream().map(ResUserDTO::new).toList();
    }

    @Transactional // Garante que a operação de criação do usuário seja atômica (ou seja, ou tudo é salvo ou nada é salvo)
    public ResUserDTO createUser(ReqUserDTO reqUserDTO) {
        User existingUser = userRepository.findUserByEmail(reqUserDTO.email());
        User user = new User(reqUserDTO);

        if (existingUser != null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Email já cadastrado!");
        }

        var savedUser = userRepository.save(user);
        return new ResUserDTO(savedUser);
    }

    @Transactional
    public ResUserDTO updateUser(ReqUserDTO reqUserDTO, Long id) {
        var user = userRepository.findById(id);

        if (user.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuário não encontrado!");
        }
        User existingUser = userRepository.findUserByEmail(reqUserDTO.email());
        if (existingUser != null && !existingUser.getId().equals(id)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Email já cadastrado!");
        }
        var userToUpdate = user.get();
        userToUpdate.setName(reqUserDTO.name() != null ? reqUserDTO.name() : userToUpdate.getName());
        userToUpdate.setEmail(reqUserDTO.email() != null ? reqUserDTO.email() : userToUpdate.getEmail());
        userToUpdate.setPassword(reqUserDTO.password() != null ? reqUserDTO.password() : userToUpdate.getPassword());
        var updatedUser = userRepository.save(userToUpdate);

        return new ResUserDTO(updatedUser);
    }

    public void deleteUserById(Long id) {
        var user = userRepository.findById(id);

        if (user.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuário não encontrado!");
        }

        userRepository.deleteById(id);
    }

}
