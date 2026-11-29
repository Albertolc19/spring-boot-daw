package com.dwes.ControladorServicioRepositorio.dto;

import com.dwes.ControladorServicioRepositorio.model.Cliente;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class ClienteOficinaRequestDTO {
    private int id;
    private List<ClienteRequestDTO> clienteRequestDTOList;
}
