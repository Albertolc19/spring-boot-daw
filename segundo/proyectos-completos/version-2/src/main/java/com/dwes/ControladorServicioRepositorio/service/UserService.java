package com.dwes.ControladorServicioRepositorio.service;

import com.dwes.ControladorServicioRepositorio.dto.EmpleadoRequestDTO;
import com.dwes.ControladorServicioRepositorio.dto.UserRequestDTO;
import com.dwes.ControladorServicioRepositorio.model.Empleado;
import com.dwes.ControladorServicioRepositorio.model.Usuario;
import com.dwes.ControladorServicioRepositorio.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService {

    private final UserRepository userRepository;

    @Autowired
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserRequestDTO getUserDtoById(Long id) {

        Usuario usuario = userRepository.findFirstById(id);

        return UserRequestDTO.builder()
                .name(usuario.getName())
                .lastname(usuario.getLastname())
                .build();
    }


    private UserRequestDTO mapToRequestDTO(Usuario usuario){
        return UserRequestDTO.builder().name(usuario.getName()).lastname(usuario.getLastname()).build();
    }

    public List<UserRequestDTO> findByLastname(String lastname) {
        List<Usuario> usuarios = userRepository.findByLastname(lastname);
        return usuarios.stream().map(this::mapToRequestDTO).collect(Collectors.toList());
    }
}