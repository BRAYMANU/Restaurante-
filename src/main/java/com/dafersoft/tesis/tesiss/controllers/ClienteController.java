package com.dafersoft.tesis.tesiss.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dafersoft.tesis.tesiss.dtos.cliente.ClienteRequestDTO;
import com.dafersoft.tesis.tesiss.dtos.cliente.ClienteResponseDTO;
import com.dafersoft.tesis.tesiss.services.ClienteServices;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/clientes")
public class ClienteController {
    private final ClienteServices clienteServices;

    public ClienteController (ClienteServices clienteServices){
        this.clienteServices = clienteServices;
    }

    @PostMapping
    public ResponseEntity<ClienteResponseDTO> CrearCliente(@Valid @RequestBody ClienteRequestDTO clienteRequestDTO){
        ClienteResponseDTO clienteCreado = clienteServices.CrearCliente(clienteRequestDTO);
        return new ResponseEntity<>(clienteCreado, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<ClienteResponseDTO>> ObtenerTodosLosClientes(){
        List<ClienteResponseDTO> clientes = clienteServices.ObtenerTodosLosClientes();
        return ResponseEntity.ok(clientes);
    }
    
}
