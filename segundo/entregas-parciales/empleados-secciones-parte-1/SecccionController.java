package com.dwes.AccesoManipulacionDatos.controller;

import com.dwes.AccesoManipulacionDatos.dto.SeccionRequestDTO;
import com.dwes.AccesoManipulacionDatos.model.Seccion;
import com.dwes.AccesoManipulacionDatos.service.SeccionService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class SecccionController {
    private final SeccionService seccionService;

    public SecccionController(SeccionService seccionService) {
        this.seccionService = seccionService;
    }

    @PostMapping("/seccion")
    public Seccion saveSeccion(
            @Valid @RequestBody Seccion seccion)
    {
        return seccionService.saveSeccion(seccion);
    }
    @GetMapping("/seccion")

    public List<SeccionRequestDTO> listaSeccion()
    {
        return seccionService.mostrarListaSeccion();
    }
    @DeleteMapping("/seccion/{id}")
    public String deleteSecciontById(@PathVariable("id")
                                     Long idSeccion)
    {
        seccionService.deleteSeccionById(
                idSeccion);
        return "Deleted Successfully";
    }
}
