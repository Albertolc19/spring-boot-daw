package com.dwes.AccesoManipulacionDatos.controller;

import com.dwes.AccesoManipulacionDatos.dto.EmpladoRequestDTO;
import com.dwes.AccesoManipulacionDatos.dto.HistoricoEmpleadoRequestDTO;
import com.dwes.AccesoManipulacionDatos.service.HistoricoEmpleadosService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class HistoricoEmpleadosController {
    private final HistoricoEmpleadosService historicoEmpleadosService;

    public HistoricoEmpleadosController(HistoricoEmpleadosService historicoEmpleadosService) {
        this.historicoEmpleadosService = historicoEmpleadosService;
    }

    // Operación READ
    @GetMapping("/empleados/salarios")

    public HistoricoEmpleadoRequestDTO listaEmpleados()
    {
        return historicoEmpleadosService.salarioEmpelados();
    }
}
