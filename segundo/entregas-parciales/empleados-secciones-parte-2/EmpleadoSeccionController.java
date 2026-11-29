package com.dwes.AccesoManipulacionDatos.controller;

import com.dwes.AccesoManipulacionDatos.service.EmpleadoSeccionService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmpleadoSeccionController {
    private final EmpleadoSeccionService empleadoSeccionService;

    public EmpleadoSeccionController(EmpleadoSeccionService empleadoSeccionService) {
        this.empleadoSeccionService = empleadoSeccionService;
    }

    @PostMapping("/asignarEmpleadoASeccion")
    public String asignarEmpleadoASeccion(@RequestParam Long empleadoId, @RequestParam Long seccionId){
        try {
            empleadoSeccionService.asignarEmpleadoASeccion(empleadoId, seccionId);
            return "Empleado asignado a seccion correctamente";
        } catch (IllegalArgumentException e) {
            return e.getMessage();
        }
    }
}
