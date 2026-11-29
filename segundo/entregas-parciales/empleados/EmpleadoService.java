package com.dwes.ControladorServicioRepositorio.service;

import com.dwes.ControladorServicioRepositorio.dto.EmpleadoRequestDTO;
import com.dwes.ControladorServicioRepositorio.dto.UserRequestDTO;
import com.dwes.ControladorServicioRepositorio.model.Empleado;
import com.dwes.ControladorServicioRepositorio.repository.EmpleadoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EmpleadoService {

    private final EmpleadoRepository empleadoRepository;

    @Autowired
    public EmpleadoService(EmpleadoRepository empleadoRepository) {
        this.empleadoRepository = empleadoRepository;
    }

    private EmpleadoRequestDTO mapToRequestDTO(Empleado empleado) {
        return EmpleadoRequestDTO.builder().nombre(empleado.getNombre()).apellido(empleado.getApellido()).direccion(empleado.getDireccion()).build();
    }

    public EmpleadoRequestDTO findById(Long id) {
        Empleado empleado = empleadoRepository.findById(id).orElse(null);

        return mapToRequestDTO(empleado);
    }

    public List<EmpleadoRequestDTO> findByTelefono(String telefono) {
        List<Empleado> empleados = empleadoRepository.findByTelefono(telefono);
        return empleados.stream().map(this::mapToRequestDTO).collect(Collectors.toList());
    }

    public List<EmpleadoRequestDTO> findAll() {
        List<Empleado> empleados = empleadoRepository.findAll();
        return empleados.stream().map(this::mapToRequestDTO).collect(Collectors.toList());
    }

    public List<EmpleadoRequestDTO> findAllByOrderByApellido() {
        List<Empleado> empleados = empleadoRepository.findAllByOrderByApellido();
        return empleados.stream().map(this::mapToRequestDTO).collect(Collectors.toList());
    }

}
