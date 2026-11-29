package com.dwes.AccesoManipulacionDatos.service;

import com.dwes.AccesoManipulacionDatos.model.Empleado;
import com.dwes.AccesoManipulacionDatos.model.EmpleadoSeccion;
import com.dwes.AccesoManipulacionDatos.model.Seccion;
import com.dwes.AccesoManipulacionDatos.repository.EmpleadoRepository;
import com.dwes.AccesoManipulacionDatos.repository.EmpleadoSeccionRepository;
import com.dwes.AccesoManipulacionDatos.repository.SeccionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class EmpleadoSeccionService {
    private final EmpleadoRepository empleadoRepository;
    private final SeccionRepository seccionRepository;
    private final EmpleadoSeccionRepository empleadoSeccionRepository;

    public EmpleadoSeccionService(EmpleadoRepository empleadoRepository, SeccionRepository seccionRepository, EmpleadoSeccionRepository empleadoSeccionRepository) {
        this.empleadoRepository = empleadoRepository;
        this.seccionRepository = seccionRepository;
        this.empleadoSeccionRepository = empleadoSeccionRepository;
    }

    @Transactional
    public void asignarEmpleadoASeccion(Long empleadoId, Long seccionId) {
        Optional<Empleado> optionalEmpleado = empleadoRepository.findById(empleadoId);
        Optional<Seccion> optionalSeccion = seccionRepository.findById(seccionId);

        if (optionalEmpleado.isPresent() && optionalSeccion.isPresent()) {
            Empleado empleado = optionalEmpleado.get();
            Seccion seccion = optionalSeccion.get();

            // Crear una nueva instancia de EmpleadoSeccion
            EmpleadoSeccion empleadoSeccion = new EmpleadoSeccion();
            empleadoSeccion.setEmpleado(empleado);
            empleadoSeccion.setSeccion(seccion);
            empleadoSeccion.setId_empleado(empleado.getId());
            empleadoSeccion.setId_seccion(seccion.getId());

            empleadoSeccionRepository.save(empleadoSeccion);

        } else {
            // Manejar el caso en que no se encuentre el empleado o la sección
            throw new IllegalArgumentException("Empleado o sección no encontrados");
        }
    }
}
