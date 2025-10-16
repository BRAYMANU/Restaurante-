package com.dafersoft.tesis.tesiss.controllers;

import java.util.List;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dafersoft.tesis.tesiss.dtos.SedeRequestDTO;
import com.dafersoft.tesis.tesiss.dtos.SedeResponseDTO;
import com.dafersoft.tesis.tesiss.services.SedeServices;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/sedes")

public class SedeController {

    private final SedeServices sedeServices;
    public SedeController(SedeServices sedeServices){
        this.sedeServices=sedeServices;
    }

    //endpoint para crear una nueva sede de tipo POST
    @PostMapping
    public ResponseEntity<SedeResponseDTO> CrearNuevaSede(@Valid @RequestBody SedeRequestDTO sedeRequestDTO){
        SedeResponseDTO nuevaSede =sedeServices.CrearSede(sedeRequestDTO);
        return new ResponseEntity<>(nuevaSede, HttpStatus.CREATED);
    }

    //endpoint para leer todas las sedes que existen en la base de datos
    @GetMapping
    public ResponseEntity<List<SedeResponseDTO>> ObtenerSedes(){
        List<SedeResponseDTO> sedes = sedeServices.ObtenerTodasLasSedes();
        return ResponseEntity.ok(sedes);
    }

    //El {id} en la url es una variable de ruta
    @GetMapping("/{id}")
    public ResponseEntity<SedeResponseDTO> ObtenerSedePorId(@PathVariable Integer id){
        //1. PathVariable extrae el valor de {id} de la url
        SedeResponseDTO sede = sedeServices.ObtenerSedePorId(id);
        return ResponseEntity.ok(sede);
    }

    //Editar
    @PutMapping("/{id}")
    public ResponseEntity<SedeResponseDTO> ActualizarSede (@PathVariable Integer id, @Valid @RequestBody SedeRequestDTO sedeRequestDTO){
        SedeResponseDTO sedeActualizda = sedeServices.ActualizarSede(id, sedeRequestDTO);
        return ResponseEntity.ok(sedeActualizda);
    }

    //eliminar
    @DeleteMapping("/{id}")
    public ResponseEntity<Void>EliminarSede(@PathVariable Integer id){
        sedeServices.EliminarSede(id);
        //1.el codigo 204 not content es el estandar para una eliminacion
        return ResponseEntity.noContent().build();
    }



    @GetMapping("/hola")
    public String decirHola(){
        return "El servidor de tesis esta funcionando";
    }



    
}
