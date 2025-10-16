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

import com.dafersoft.tesis.tesiss.services.MenuServices;

import jakarta.validation.Valid;

import com.dafersoft.tesis.tesiss.dtos.MenuRequestDTO;
import com.dafersoft.tesis.tesiss.dtos.MenuResponseDTO;



@RestController
@RequestMapping("/api/menus")
public class MenuController {
    private final MenuServices menuServices;
    public MenuController(MenuServices menuServices){
        this.menuServices = menuServices;
    }
    //endpoint para crera un nuevo menu de tipo post
    @PostMapping
    public ResponseEntity<MenuResponseDTO> CrearNuevoMenu(@Valid @RequestBody MenuRequestDTO menuRequestDTO){
        MenuResponseDTO nuevoMenu = menuServices.CrearMenu(menuRequestDTO);
        return new ResponseEntity<>(nuevoMenu, HttpStatus.CREATED);
    }

    //endpoint para leer todos los menus que existen 
    @GetMapping
    public ResponseEntity<List<MenuResponseDTO>> obtenerMenus(){
        List<MenuResponseDTO> menu = menuServices.obtenerTodosLosMenus();
        return ResponseEntity.ok(menu);
    }

    //endpoint para obtener sede por id 
    //el {id} en la url es una variable de ruta
    @GetMapping("/{id}")
    public ResponseEntity<MenuResponseDTO>ObtenerMenuPorId(@PathVariable Integer id){
        //@PathVariable extrae el valor de {id} de la url
        MenuResponseDTO menuActualizado = menuServices.ObtenerMenuPorId(id);
        return ResponseEntity.ok(menuActualizado); 
    }

    //Editar
    @PutMapping("/{id}")
    public ResponseEntity<MenuResponseDTO>actualizarMenu(@PathVariable Integer id, @RequestBody MenuRequestDTO menuRequestDTO){
        MenuResponseDTO menuActualizado = menuServices.ActualizarMenu(id, menuRequestDTO);
        return ResponseEntity.ok(menuActualizado);
    }

    //Eliminar
    @DeleteMapping("/{id}")
    public ResponseEntity<Void>EliminarMenu(@PathVariable Integer id){
        menuServices.EliminarMenu(id);
        
        return ResponseEntity.noContent().build();
    }
    
}
