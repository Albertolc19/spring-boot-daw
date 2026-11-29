package com.dwes.ControladorServicioRepositorio.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UserRequestDTO {
    private String name;
    private String lastname;
}