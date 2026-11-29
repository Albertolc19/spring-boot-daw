package com.dwes.ControladorServicioRepositorio.controller;

import com.dwes.ControladorServicioRepositorio.dto.ClienteRequestDTO;
import com.dwes.ControladorServicioRepositorio.model.Cliente;
import com.dwes.ControladorServicioRepositorio.service.ClienteService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
    @RequestMapping("/clientes")
    public class ClienteController {

        private final ClienteService clienteService;

        public ClienteController(ClienteService clienteService) {
            this.clienteService = clienteService;
        }

        @GetMapping("/buscar")
        public List<ClienteRequestDTO> buscarPorNombreYApellidos(
                @RequestParam String nombre,
                @RequestParam String apellidos) {

            return clienteService.buscarPorNombreYApellidos(nombre, apellidos);
        }

        @GetMapping("/oficina/{idOficina}")
        public List<ClienteRequestDTO> buscarPorOficina(@PathVariable Long idOficina) {
            return clienteService.buscarPorOficina(idOficina);
        }
    }
