package com.dafersoft.tesis.tesiss.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.dafersoft.tesis.tesiss.dtos.SedeRequestDTO;
import com.dafersoft.tesis.tesiss.dtos.SedeResponseDTO;
import com.dafersoft.tesis.tesiss.entitis.Sedes;
import com.dafersoft.tesis.tesiss.exceptions.ResourceNotFoundException;
import com.dafersoft.tesis.tesiss.repositories.SedeRepository;

@Service//indica la logica del negocio
public class SedeServices {
    private final SedeRepository sedeRepository;

    //inyeccion de dependencias por constructor
    public SedeServices (SedeRepository sedeRepository){
        this.sedeRepository = sedeRepository;
    }

    //metodos para crear una nueva sede
    public SedeResponseDTO CrearSede(SedeRequestDTO SedeRequestDTO){
        //1. CONVERTIR EL DTO DE ENTRADA A UNA ENTIDAD SEDE
        Sedes nuevaSede = new Sedes();
        nuevaSede.setNombreSede(SedeRequestDTO.getNombreSede());
        nuevaSede.setDireccion(SedeRequestDTO.getDireccion());
        nuevaSede.setTelefono(SedeRequestDTO.getTelefono());

        //2.guradamos la entidad en la base de datos.
        Sedes SedeGuardada = sedeRepository.save(nuevaSede);

        //3. convertimos la netidad guradada en la base de datos
        return convertirA_DTO(SedeGuardada);

    }

    //metodo para obtener todas las sedes 
    public List<SedeResponseDTO> ObtenerTodasLasSedes(){
        //1. Obtenemos todas las listas de todas las entidades Sede.
        List<Sedes> sedess = sedeRepository.findAll();


        //2. convertimos cada entidad de la lista a su DTO correspondiente
        return sedess.stream()
                .map(this::convertirA_DTO)
                .collect(Collectors.toList());

    }

    //creamos metodo privado para reutilizar la logica de cnversion

    private SedeResponseDTO convertirA_DTO(Sedes sedes){
        SedeResponseDTO dto = new SedeResponseDTO();
        dto.setId(sedes.getId());
        dto.setNombreSede(sedes.getNombreSede());
        dto.setDireccion(sedes.getDireccion());
        dto.setTelefono(sedes.getTelefono());

        return dto;
    }

    //metodo para obtener sedePor id
    public SedeResponseDTO ObtenerSedePorId(Integer id){
        //1.buscar sede por id. findByid 
        Sedes sede = sedeRepository.findById(id)
                // si no lo encuentra lanza nuetra esepcion personalizada
                .orElseThrow(()->new ResourceNotFoundException("Sede no encontrada con el ID: "+id));

        //3. si la encuentra la convierte DTO y la devuelve
        return convertirA_DTO(sede);
    }

    //metodo para actualizar sede
    public SedeResponseDTO ActualizarSede(Integer id, SedeRequestDTO sedeRequestDTO){
        //1. Buscar si la sede que se quiere actualizar existe 
        Sedes sedesExitente = sedeRepository.findById(id)
        .orElseThrow(()->new ResourceNotFoundException("Sede no se encuentra con el id: "+id));

        //2. vamos a ctualizar los datos con los DTO
        sedesExitente.setNombreSede(sedeRequestDTO.getNombreSede());
        sedesExitente.setDireccion(sedeRequestDTO.getDireccion());
        sedesExitente.setTelefono(sedeRequestDTO.getTelefono());

        //3.Guardar la entidad actualizada en la bse de datos
        Sedes sedeaCtualizada = sedeRepository.save(sedesExitente);

        //4.Convertir al DTO y devolver el resultado
        return convertirA_DTO(sedeaCtualizada);
    }
    

    //metodo para eliminar sede
    public void EliminarSede(Integer id){
        //1.verificamos que la sede exista
        if(!sedeRepository.existsById(id)){
            throw new ResourceNotFoundException("no se puede eliminar.Sede no encontrada : "+id);
        }
        //2. ssi existe la eliminamos
        sedeRepository.deleteById(id);

    }


}
