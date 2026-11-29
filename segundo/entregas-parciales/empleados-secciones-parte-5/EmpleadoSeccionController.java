package com.dwes.AccesoManipulacionDatos.controller;

import com.dwes.AccesoManipulacionDatos.dto.EmpladoRequestDTO;
import com.dwes.AccesoManipulacionDatos.model.Empleado;
import com.dwes.AccesoManipulacionDatos.service.EmpleadoSeccionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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

    @GetMapping("/empleadosSecion")
    public List<EmpladoRequestDTO> obtenerEmpleadosSeccion(Long idSeccion){
        return empleadoSeccionService.getEmpleadoSeccion(idSeccion);
    }

    @PutMapping("/empelados/{empleadoId}/cambiar-seccion")
    public String cambiarSeccionEmpleado(@PathVariable Long empleadoId, @RequestParam Long seccionIdAntigua, @RequestParam Long seccionIdNueva){
        empleadoSeccionService.cambiarSeccion(empleadoId,seccionIdAntigua,seccionIdNueva);
        return "Se ha actualizado la seccion del empleado";
    }
    @DeleteMapping("/empleados/{seccionId}/secciones/{empleadoId}")
    public String borrarEmpleadoSeccion(@PathVariable Long empleadoId, @PathVariable Long seccionId) {
        String resultado="";
        resultado=empleadoSeccionService.borrarEmpleadoSeccion(seccionId, empleadoId);
        return resultado;
    }
}
