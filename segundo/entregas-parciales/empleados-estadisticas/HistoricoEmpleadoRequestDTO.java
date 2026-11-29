package com.dwes.AccesoManipulacionDatos.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class HistoricoEmpleadoRequestDTO {
    private int salarioMedio;
    private int salarioMaximo;
    private int salarioMinimo;
}
