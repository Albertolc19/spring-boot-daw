package com.dwes.AccesoManipulacionDatos.service;

import com.dwes.AccesoManipulacionDatos.dto.SeccionRequestDTO;
import com.dwes.AccesoManipulacionDatos.model.Seccion;
import com.dwes.AccesoManipulacionDatos.repository.SeccionRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class SeccionService {
    private final SeccionRepository seccionRepository;

    public SeccionService(SeccionRepository seccionRepository) {
        this.seccionRepository = seccionRepository;
    }

    private SeccionRequestDTO mapToRequestDTO(Seccion seccion) {
        return SeccionRequestDTO.builder().nombre(seccion.getNombre()).build();
    }

    // operation CREATE
    public Seccion saveSeccion(Seccion seccion)
    {
        return seccionRepository.save(seccion);
    }

    // Read operation
    public List<SeccionRequestDTO> mostrarListaSeccion()
    {
        List<Seccion> seccions= seccionRepository.findAll();
        return seccions.stream().map(this::mapToRequestDTO).collect(Collectors.toList());
    }

    // Delete operation
    public void deleteSeccionById(Long idSeccion)
    {
        seccionRepository.deleteById(idSeccion);
    }
}
