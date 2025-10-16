package com.dafersoft.tesis.tesiss.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data

public class EmpleadoRequestDTO {
    @NotBlank(message = "El nombre del empleado no puede estar vacio")
    private String nombre;

    @NotBlank(message = "El cargo que tiene el empleado no puede quedar vacio")
    private String cargo;

    @NotNull(message = "El salario que tiene el empelado no pude quedar vacio")
    private Double salario;   

    
}
