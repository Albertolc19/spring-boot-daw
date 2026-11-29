package com.dwes.ControladorServicioRepositorio.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ProductoRequestDTO {
    private String nombre;
    private String categoria;
    private Double precio;
}
