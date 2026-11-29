package com.dwes.AccesoManipulacionDatos.service;

import com.dwes.AccesoManipulacionDatos.dto.EmpladoRequestDTO;
import com.dwes.AccesoManipulacionDatos.dto.HistoricoEmpleadoRequestDTO;
import com.dwes.AccesoManipulacionDatos.dto.SeccionRequestDTO;
import com.dwes.AccesoManipulacionDatos.model.Empleado;
import com.dwes.AccesoManipulacionDatos.model.Seccion;
import com.dwes.AccesoManipulacionDatos.repository.EmpleadoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class HistoricoEmpleadosService {
    private final EmpleadoRepository empleadoRepository;

    public HistoricoEmpleadosService(EmpleadoRepository empleadoRepository) {
        this.empleadoRepository = empleadoRepository;
    }
    private HistoricoEmpleadoRequestDTO mapToRequestDTO(List<Empleado> empleados){
        int salarioMedio=0;
        int salarioMinimo=1000000;
        int salarioMaximoVariable =0;
        for(Empleado empleado: empleados){
            if(salarioMaximoVariable < empleado.getSalario()){
                salarioMaximoVariable =empleado.getSalario();
            }
            if(salarioMinimo > empleado.getSalario()){
                salarioMinimo=empleado.getSalario();
            }
            salarioMedio+=empleado.getSalario();
        }
        return HistoricoEmpleadoRequestDTO.builder()
                .salarioMaximo(salarioMaximoVariable)
                .salarioMinimo(salarioMinimo)
                .salarioMedio(salarioMedio / empleados.size())
                .build();
    }
    public HistoricoEmpleadoRequestDTO salarioEmpelados()
    {
        List<Empleado> empleados= empleadoRepository.findAll();
        return mapToRequestDTO(empleados);
    }
}
