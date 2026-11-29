package com.dwes.ControladorServicioRepositorio.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class OficinaRequestDTO {
    private String nombre;
    private String ciudad;
}
