package com.dwes.AccesoManipulacionDatos.controller;

import com.dwes.AccesoManipulacionDatos.dto.LibroRequestDTO;
import com.dwes.AccesoManipulacionDatos.dto.LibrosCantidadRequestDTO;
import com.dwes.AccesoManipulacionDatos.model.Departamento;
import com.dwes.AccesoManipulacionDatos.model.Libro;
import com.dwes.AccesoManipulacionDatos.service.BibliotecaService;
import com.dwes.AccesoManipulacionDatos.service.DepartamentoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class BibliotecaController {
    private final BibliotecaService bibliotecaService;

    @Autowired
    public BibliotecaController(BibliotecaService bibliotecaService) {
        this.bibliotecaService = bibliotecaService;
    }

    // Operación CREATE
    @PostMapping("/biblioteca")
    public Libro saveDepartment(@Valid @RequestBody Libro libro) {
        return bibliotecaService.saveLibro(libro);
    }

    // Operación READ
    @GetMapping("/biblioteca")
    public List<LibroRequestDTO> bibliotecaLibros()
    {
        return bibliotecaService.encontrarTodos();
    }
    @GetMapping("/biblioteca/id/{id}")
    public LibroRequestDTO bibliotecaLibros(Long id) {return bibliotecaService.encontrarPorId(id);}
    @GetMapping("/biblioteca/cantidad")
    public LibrosCantidadRequestDTO bibliotecaLibrosCantidad(){return bibliotecaService.getLibrosYCantidadTotal();}

    // Operación UPDATE
    @PutMapping("/biblioteca/{id}")
    public Libro updateDepartment(@RequestBody Libro libro, @PathVariable("id") Long idlibro) {
        return bibliotecaService.updateBiblioteca(libro, idlibro);
    }

    // Operación DELETE
    @DeleteMapping("/biblioteca/borrar/{id}")
    public String deleteDepartmentById(@PathVariable("id") Long idlibros) {
        bibliotecaService.deleteDepartmentById(idlibros);
        return "Deleted Successfully";
    }
}
