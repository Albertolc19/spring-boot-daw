package com.dwes.AccesoManipulacionDatos.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
@Entity
public class Empleado {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;

    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;

    private String apellido;

    @Email(message = "El correo electrónico no es válido")
    private String correo_electronico;

    @Min(value = 600, message = "El salario mínimo es 600")
    private int salario;
}
