package com.dafersoft.tesis.tesiss.dtos;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class MesaRequestDTO {
    
    @NotNull(message = "El numero de la mesa no puede estar vacio")
    private Integer numero;

    @NotNull(message =  "la capacidad que tiene la mesa no puede quedar vacia")
    private Integer capacidad;

    @NotNull(message = "la disponibilidad de la mesa no puede quedar vacia")
    private Boolean estado;


}
