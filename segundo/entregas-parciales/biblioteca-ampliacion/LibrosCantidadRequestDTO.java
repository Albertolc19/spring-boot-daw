package com.dwes.AccesoManipulacionDatos.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class LibrosCantidadRequestDTO{
    private List<LibroRequestDTO> libros;
    private int cantidadTotal;
}
