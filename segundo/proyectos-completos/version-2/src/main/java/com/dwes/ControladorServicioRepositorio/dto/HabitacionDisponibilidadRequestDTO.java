package com.dwes.ControladorServicioRepositorio.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;

@Data
@Builder
public class HabitacionDisponibilidadRequestDTO {
    private int id;
    private String tipoHabitacion;
    private Double precio;
    private LocalDate fecha;

}
