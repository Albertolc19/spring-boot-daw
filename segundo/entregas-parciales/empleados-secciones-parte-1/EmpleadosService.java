package com.dwes.AccesoManipulacionDatos.service;

import com.dwes.AccesoManipulacionDatos.dto.EmpladoRequestDTO;
import com.dwes.AccesoManipulacionDatos.dto.LibroRequestDTO;
import com.dwes.AccesoManipulacionDatos.model.Departamento;
import com.dwes.AccesoManipulacionDatos.model.Empleado;
import com.dwes.AccesoManipulacionDatos.model.Libro;
import com.dwes.AccesoManipulacionDatos.repository.EmpleadoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
public class EmpleadosService {
    private final EmpleadoRepository empleadoRepository;

    public EmpleadosService(EmpleadoRepository empleadoRepository) {
        this.empleadoRepository = empleadoRepository;
    }

    private EmpladoRequestDTO mapToRequestDTO(Empleado empleado) {
        return EmpladoRequestDTO.builder().nombre(empleado.getNombre()).apellido(empleado.getApellido()).correoElectronico(empleado.getCorreo_electronico()).build();
    }

    // operation CREATE
    public Empleado saveEnpleado(Empleado empleado)
    {
        return empleadoRepository.save(empleado);
    }

    // Read operation
    public List<EmpladoRequestDTO> mostrarListaEmpleados()
    {
        List<Empleado> empleados= empleadoRepository.findAll();
        return empleados.stream().map(this::mapToRequestDTO).collect(Collectors.toList());

    }

    // Delete operation
    public void deleteEmpleadoById(Long idEmpleado)
    {
        empleadoRepository.deleteById(idEmpleado);
    }

}
