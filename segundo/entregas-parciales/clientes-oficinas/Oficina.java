package com.dwes.ControladorServicioRepositorio.model;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Data
@Entity
public class Oficina {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @OneToMany(mappedBy = "oficina")
    private List<Cliente> clienteLista;

    private String nombre;
    private String direccion;
    private String ciudad;
    private String telefono;

}
