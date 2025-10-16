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

import com.dafersoft.tesis.tesiss.dtos.MesaRequestDTO;
import com.dafersoft.tesis.tesiss.dtos.MesaResponseDTO;
import com.dafersoft.tesis.tesiss.services.MesaServices;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/mesas")
public class MesaController {
    private final MesaServices mesaServices;

    public MesaController(MesaServices mesaServices){
        this.mesaServices = mesaServices;
    }

    //endpoin para crear una nueva sede de tipo POST
    @PostMapping
    public ResponseEntity<MesaResponseDTO> CrearNuevaMesa(@Valid @RequestBody MesaRequestDTO mesaRequestDTO){
        MesaResponseDTO nuevaMesa = mesaServices.CrearMesa(mesaRequestDTO);
        return new ResponseEntity<>(nuevaMesa, HttpStatus.CREATED);
    }

    //enspoin para traer todas las mesas que existan en la base de datos 
    @GetMapping
    public ResponseEntity<List<MesaResponseDTO>> ObtenerMesas (){
        List<MesaResponseDTO> mesas = mesaServices.ObtenerTodasLasMesas();
        return ResponseEntity.ok(mesas);
    }

    //endpoint para obtener mesa por el id
    //El {id} en la url es una variable de ruta
    @GetMapping("/{id}")
    public ResponseEntity<MesaResponseDTO> ObtenerMesaPorId(@PathVariable Integer id){
        //1.Pathvariable extrae el valor de {id} de la url
        MesaResponseDTO mesa = mesaServices.ObtenerMesaPorId(id);
        return ResponseEntity.ok(mesa);
    }

    //para ectualizar 
    @PutMapping("/{id}")
    public ResponseEntity<MesaResponseDTO> ActualizarMesa(@PathVariable Integer id, @Valid @RequestBody MesaRequestDTO mesaRequestDTO){
        MesaResponseDTO mesaActualizada = mesaServices.ActualizarMesa(id, mesaRequestDTO);
        return ResponseEntity.ok(mesaActualizada);   
    }

    //eliminira
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> EliminarMesa(@PathVariable Integer id){
        mesaServices.EliminarMesa(id);
        //1.el codigo 204 not content es el estandar para una eliminacion
        return ResponseEntity.noContent().build();

    }
    
}
