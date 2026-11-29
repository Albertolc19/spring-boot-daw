package com.dwes.ControladorServicioRepositorio.service;

import com.dwes.ControladorServicioRepositorio.dto.ClienteOficinaRequestDTO;
import com.dwes.ControladorServicioRepositorio.dto.ClienteRequestDTO;
import com.dwes.ControladorServicioRepositorio.model.Cliente;
import com.dwes.ControladorServicioRepositorio.model.Oficina;
import com.dwes.ControladorServicioRepositorio.repository.ClienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ClienteService {
    private final ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    private ClienteRequestDTO mapToRequestDTO(Cliente cliente) {
        return ClienteRequestDTO.builder()
                .dni(cliente.getDni())
                .nombre(cliente.getNombre())
                .apellidos(cliente.getApellidos())
                .idOficina(cliente.getOficina().getId())
                .build();
    }
    public List<ClienteRequestDTO> buscarPorNombreYApellidos(String nombre, String apellidos) {
        List<Cliente> cliente=clienteRepository.findByNombreAndApellidos(nombre, apellidos);
    return cliente.stream().map(this::mapToRequestDTO).collect(Collectors.toList());
    }

    public List<ClienteRequestDTO> buscarPorOficina(Long idOficina) {
        List<Cliente> cliente=clienteRepository.findByOficinaId(idOficina);
        return cliente.stream().map(this::mapToRequestDTO).collect(Collectors.toList());
    }

}
