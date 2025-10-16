package com.dafersoft.tesis.tesiss.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
@Data

public class MenuRequestDTO {
    @NotBlank(message = "el nombre del menu no puede quedar vacio")
    private String nombre;

    @NotBlank(message = "la descripcion del menu no puede quedar vacio")
    private String descripcion;

    @NotNull(message = "el precio del menu no puede estar vacio")
    private Double precio;

    private Boolean disponible;
    
}
