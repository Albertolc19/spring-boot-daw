package com.dwes.AccesoManipulacionDatos.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class TotalVueloRequestDTO {
    private long id;
    private int capacidad;
    private int precio;
    private double total;
}
