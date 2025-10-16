package com.dafersoft.tesis.tesiss.dtos;

import lombok.Data;

@Data
public class EmpleadoResponseDTO {
    private Integer id;
    private String nombre;
    private String cargo;
    private Double salario; 
}
