package com.dwes.ControladorServicioRepositorio.controller;

import com.dwes.ControladorServicioRepositorio.dto.EmpleadoRequestDTO;
import com.dwes.ControladorServicioRepositorio.dto.UserRequestDTO;
import com.dwes.ControladorServicioRepositorio.model.Empleado;
import com.dwes.ControladorServicioRepositorio.service.EmpleadoService;
import com.dwes.ControladorServicioRepositorio.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/empleados")
public class EmpleadoController {
    private final EmpleadoService empleadoService;

    @Autowired
    public EmpleadoController(EmpleadoService empleadoService) {
        this.empleadoService = empleadoService;
    }

    @GetMapping("/id/{id}")
    public EmpleadoRequestDTO findById(@PathVariable Long id){
        return empleadoService.findById(id);
    }

    @GetMapping("/numero/{telefono}")
    public List<EmpleadoRequestDTO> findByTelefono(@PathVariable String telefono){
        return empleadoService.findByTelefono(telefono);
    }

    @GetMapping("/listaEmpleados")
    public List<EmpleadoRequestDTO> findByAll(){
        return empleadoService.findAll();
    }

    @GetMapping("/apellidos")
    public List<EmpleadoRequestDTO> findAllByOrderByApellido(){
        return empleadoService.findAllByOrderByApellido();
    }
}
