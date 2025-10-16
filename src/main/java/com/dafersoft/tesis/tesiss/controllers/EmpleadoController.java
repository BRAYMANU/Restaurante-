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


import com.dafersoft.tesis.tesiss.services.EmpleadoServices;

import jakarta.validation.Valid;

import com.dafersoft.tesis.tesiss.dtos.EmpleadoResponseDTO;

import com.dafersoft.tesis.tesiss.dtos.EmpleadoRequestDTO;

@RestController
@RequestMapping("/api/empleados")



public class EmpleadoController {
    private final EmpleadoServices empleadoServices;

    public EmpleadoController (EmpleadoServices empleadoServices){
        this.empleadoServices = empleadoServices;
    }

    // endpoint para crear un nuevo empleado de tipo Post
    @PostMapping
    public ResponseEntity<EmpleadoResponseDTO>CrearEmpleado(@Valid @RequestBody EmpleadoRequestDTO empleadoRequestDTO){
        EmpleadoResponseDTO nuevoEmpleado = empleadoServices.CrearEmpleado(empleadoRequestDTO);
        return new ResponseEntity<>(nuevoEmpleado,HttpStatus.CREATED);
    }

    // endpoint para leer todos los empleados que existen en la base de datos
    @GetMapping
    public ResponseEntity<List<EmpleadoResponseDTO>> ObtenerEmpleados(){
        List<EmpleadoResponseDTO> empleados = empleadoServices.ObtetenerTodasLasEmpleados();
        return ResponseEntity.ok(empleados);
    }

    //endpoint para buscar por id
    //el {id} en la url es una variable de ruta 
    @GetMapping("/{id}")
    public ResponseEntity<EmpleadoResponseDTO> ObtenerEmpleadoPorId(@PathVariable Integer id){
        //@PathVariable extrae el valor de {id} de la url
        EmpleadoResponseDTO empleado = empleadoServices.ObtenerEmpleadoPorId(id);
        return ResponseEntity.ok(empleado);
    }

    //Editar
    @PutMapping("/{id}")
    public ResponseEntity<EmpleadoResponseDTO> ActualizarEmpleado(@PathVariable Integer id, @Valid @RequestBody EmpleadoRequestDTO empleadoRequestDTO){
        EmpleadoResponseDTO empleadoActualizado = empleadoServices.ActualizarEmpleado(id, empleadoRequestDTO);
        return ResponseEntity.ok(empleadoActualizado);
    }


    //eliminar
    @DeleteMapping("/{id}")
    public ResponseEntity<Void>EliminarEmpleado(@PathVariable Integer id){
        empleadoServices.EliminarEmpleado(id);
        return ResponseEntity.noContent().build();
    }



    
}
