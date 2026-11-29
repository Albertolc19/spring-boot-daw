package com.dwes.AccesoManipulacionDatos.service;

import com.dwes.AccesoManipulacionDatos.dto.TotalVueloRequestDTO;
import com.dwes.AccesoManipulacionDatos.dto.VueloRequestDTO;
import com.dwes.AccesoManipulacionDatos.model.Vuelo;
import com.dwes.AccesoManipulacionDatos.repository.VueloRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

import static org.antlr.v4.runtime.tree.xpath.XPath.findAll;

@Service
public class VueloTotalService {
    private final VueloRepository vueloRepository;

    public VueloTotalService(VueloRepository vueloRepository) {
        this.vueloRepository = vueloRepository;
    }

    private TotalVueloRequestDTO mapToRequestDTO(Vuelo vuelo) {
        return TotalVueloRequestDTO.builder().id(vuelo.getId()).capacidad(vuelo.getCapacidad_asientos()).precio(vuelo.getPrecio()).total(((vuelo.getPrecio()* vuelo.getCapacidad_asientos())/12)*1000).build();
    }
    public List<TotalVueloRequestDTO> mostrarTotal(){
        List<Vuelo> vuelos= vueloRepository.findAll();
        return vuelos.stream().map(this::mapToRequestDTO).collect(Collectors.toList());
    }
}
