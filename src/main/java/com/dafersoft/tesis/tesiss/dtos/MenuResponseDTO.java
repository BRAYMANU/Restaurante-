package com.dafersoft.tesis.tesiss.dtos;

import lombok.Data;

@Data
public class MenuResponseDTO {
    private Integer id;
    private String nombre;
    private String descripcion;
    private Double precio;
    private Boolean disponible;    
}
