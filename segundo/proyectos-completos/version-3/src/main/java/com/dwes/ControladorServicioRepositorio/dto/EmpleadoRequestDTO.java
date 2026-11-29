package com.dwes.ControladorServicioRepositorio.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class EmpleadoRequestDTO {
    private String nombre;
    private String apellido;
    private String direccion;
}
