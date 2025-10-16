package com.dafersoft.tesis.tesiss.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import com.dafersoft.tesis.tesiss.dtos.EmpleadoRequestDTO;
import com.dafersoft.tesis.tesiss.dtos.EmpleadoResponseDTO;
import com.dafersoft.tesis.tesiss.entitis.Empleado;
import com.dafersoft.tesis.tesiss.exceptions.ResourceNotFoundException;
import com.dafersoft.tesis.tesiss.repositories.EmpleadoRepository;

@Service//inidico la logica del negocio 

public class EmpleadoServices {
    private final EmpleadoRepository empleadoRepository;

    //inyeccion de dependencias por cosntructor
    public EmpleadoServices(EmpleadoRepository empleadoRepository){
        this.empleadoRepository = empleadoRepository;
    }

    //metodo para crear una nueva sede
    public EmpleadoResponseDTO CrearEmpleado(EmpleadoRequestDTO empleadoRequestDTO){
        Empleado nuevoEmpleado = new Empleado();
        nuevoEmpleado.setNombre(empleadoRequestDTO.getNombre());
        nuevoEmpleado.setCargo(empleadoRequestDTO.getCargo());
        nuevoEmpleado.setSalario(empleadoRequestDTO.getSalario());

        //Guardamos la entidad en la base de datos
        Empleado EmpleadoGuardado = empleadoRepository.save(nuevoEmpleado);

        //convertimos la entidad guardad en la base de datos
        return convertirA_DTO(EmpleadoGuardado);

    }

    //metodo para obtener todos loe empleados
    public List<EmpleadoResponseDTO>ObtetenerTodasLasEmpleados(){
        //obtenemos todas las listas de todas las entidades empleados 
        List<Empleado> empleados = empleadoRepository.findAll();

        //convertimos cada entidad de la lista a su DTO correspondiente
        return empleados.stream()
            .map(this::convertirA_DTO)
            .collect(Collectors.toList());
    } 

    //metodo para obtener empleado por id
    public EmpleadoResponseDTO  ObtenerEmpleadoPorId(Integer id){
        //1.buscar sede por id. findByid 
        Empleado empleado = empleadoRepository.findById(id)
                // si no lo encuentra lanza nuetra esepcion personalizada
                .orElseThrow(()->new ResourceNotFoundException("Empleado no encontrada con el ID: "+id));

        //3. si la encuentra la convierte DTO y la devuelve
        return convertirA_DTO(empleado);
    }

    //metodo para actualizar empleado
    public EmpleadoResponseDTO ActualizarEmpleado(Integer id, EmpleadoRequestDTO empleadoRequestDTO){
        //1.Buscar si el empleado que se quiere actualizar existe
        Empleado empleadoExistente = empleadoRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Empleado no se encuentra con el ID: "+id));

        //2.vamos a actualizar los datos con DTO
        empleadoExistente.setNombre(empleadoRequestDTO.getNombre());
        empleadoExistente.setCargo(empleadoRequestDTO.getCargo());
        empleadoExistente.setSalario(empleadoRequestDTO.getSalario());

        //3. guardamos los datos actualizados en la base de datos
        Empleado EmpleadoActualizado = empleadoRepository.save(empleadoExistente);

        //4.convertimos a DTO y devolver el resultado
        return convertirA_DTO(EmpleadoActualizado);
    }

    //metodo para eliminar Empleado
    public void EliminarEmpleado(Integer id){
        //1. verificamos si empleado existe
        if(!empleadoRepository.existsById(id)){
            throw new ResourceNotFoundException("No se puede eliminar. Empleado no encontrado: "+id);  
        }
        //2. si existe lo eliminamos
        empleadoRepository.deleteById(id);

    }

    //creamos metodo privado para reutilizar la logica de conversion
    private EmpleadoResponseDTO convertirA_DTO(Empleado empleado){
        EmpleadoResponseDTO dto = new EmpleadoResponseDTO();
        dto.setId(empleado.getId());
        dto.setNombre(empleado.getNombre());
        dto.setCargo(empleado.getCargo());
        dto.setSalario(empleado.getSalario());

        return dto;

    }


    
}
