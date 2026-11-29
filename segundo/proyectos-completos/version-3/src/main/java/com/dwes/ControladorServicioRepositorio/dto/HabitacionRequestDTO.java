package com.dwes.ControladorServicioRepositorio.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class HabitacionRequestDTO {
    private int id;
    private String tipo;
    private Double precio;
}
