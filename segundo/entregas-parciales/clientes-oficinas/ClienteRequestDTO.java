package com.dwes.ControladorServicioRepositorio.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ClienteRequestDTO {
    private String dni;
    private String nombre;
    private String apellidos;
    private Long idOficina;
}
