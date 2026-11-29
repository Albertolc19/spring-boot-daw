package com.dwes.ControladorServicioRepositorio.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity
public class Empleado {

        @Id
        @GeneratedValue(strategy = GenerationType.AUTO)
        private int id;

        private String nombre;
        private String apellido;
        private String direccion;
        private String telefono;
        private Double salario;

}
