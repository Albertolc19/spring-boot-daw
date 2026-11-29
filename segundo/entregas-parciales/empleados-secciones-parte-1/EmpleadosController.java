package com.dwes.AccesoManipulacionDatos.controller;

import com.dwes.AccesoManipulacionDatos.dto.EmpladoRequestDTO;
import com.dwes.AccesoManipulacionDatos.dto.SeccionRequestDTO;
import com.dwes.AccesoManipulacionDatos.model.Empleado;
import com.dwes.AccesoManipulacionDatos.model.Seccion;
import com.dwes.AccesoManipulacionDatos.service.EmpleadosService;
import com.dwes.AccesoManipulacionDatos.service.SeccionService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class EmpleadosController {
    private final EmpleadosService empleadosService;

    public EmpleadosController(EmpleadosService empleadosService) {
        this.empleadosService = empleadosService;
    }

    // Operación CREATE
    @PostMapping("/empleados")
    public Empleado saveDepartment(
            @Valid @RequestBody Empleado empleado)
    {
        return empleadosService.saveEnpleado(empleado);
    }



    // Operación READ
    @GetMapping("/empleados")

    public List<EmpladoRequestDTO> listaEmpleados()
    {
        return empleadosService.mostrarListaEmpleados();
    }


    // Operación DELETE
    @DeleteMapping("/empleado/{id}")
    public String deleteDepartmentById(@PathVariable("id")
                                       Long idEmpleado)
    {
        empleadosService.deleteEmpleadoById(
                idEmpleado);
        return "Deleted Successfully";
    }

}
