package com.dwes.ControladorServicioRepositorio.service;

import com.dwes.ControladorServicioRepositorio.dto.ClienteOficinaRequestDTO;
import com.dwes.ControladorServicioRepositorio.dto.ClienteRequestDTO;
import com.dwes.ControladorServicioRepositorio.dto.HabitacionDisponibilidadRequestDTO;
import com.dwes.ControladorServicioRepositorio.dto.OficinaRequestDTO;
import com.dwes.ControladorServicioRepositorio.model.Cliente;
import com.dwes.ControladorServicioRepositorio.model.Disponibilidad;
import com.dwes.ControladorServicioRepositorio.model.Habitacion;
import com.dwes.ControladorServicioRepositorio.model.Oficina;
import com.dwes.ControladorServicioRepositorio.repository.ClienteRepository;
import com.dwes.ControladorServicioRepositorio.repository.OficinaRepository;
import com.dwes.ControladorServicioRepositorio.repository.ProductoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class OficinaService {
    private final OficinaRepository oficinaRepository;

    public OficinaService(OficinaRepository oficinaRepository) {
        this.oficinaRepository = oficinaRepository;
    }

    private OficinaRequestDTO mapToRequestDTO(Oficina oficina) {
        return OficinaRequestDTO.builder().nombre(oficina.getNombre()).ciudad(oficina.getCiudad()).build();
    }
    public List<OficinaRequestDTO> buscarPorId(Long id){
        Optional<Oficina> oficinas= oficinaRepository.findById(id);
        return oficinas.stream().map(this::mapToRequestDTO).collect(Collectors.toList());
    }
    public List<OficinaRequestDTO> findAllByOficina(){
        List<Oficina> oficinas= oficinaRepository.findAllByOficina();
        return oficinas.stream().map(this::mapToRequestDTO).collect(Collectors.toList());
    }


}
