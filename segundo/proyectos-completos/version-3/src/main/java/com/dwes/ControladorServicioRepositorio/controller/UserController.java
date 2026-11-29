package com.dwes.ControladorServicioRepositorio.controller;

import com.dwes.ControladorServicioRepositorio.dto.UserRequestDTO;
import com.dwes.ControladorServicioRepositorio.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import java.util.List;

@RestController
@RequestMapping("/usuarios")
public class UserController {
    private final UserService userService;

    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/{id}")
    public UserRequestDTO getUsuarioById(@PathVariable Long id){
        return userService.getUserDtoById(id);
    }
    @GetMapping("/usuarios/apellido/{lastname}")
    public ResponseEntity<List<UserRequestDTO>> findByLastname(
            @PathVariable String lastname) {

        List<UserRequestDTO> users = userService.findByLastname(lastname);

        if (users.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        } else {
            return ResponseEntity.ok(users);
        }
    }
}
