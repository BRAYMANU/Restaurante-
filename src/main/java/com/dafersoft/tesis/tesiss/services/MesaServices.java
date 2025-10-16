package com.dafersoft.tesis.tesiss.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.dafersoft.tesis.tesiss.dtos.MesaRequestDTO;
import com.dafersoft.tesis.tesiss.dtos.MesaResponseDTO;
import com.dafersoft.tesis.tesiss.entitis.Mesa;
import com.dafersoft.tesis.tesiss.exceptions.ResourceNotFoundException;
import com.dafersoft.tesis.tesiss.repositories.MesaRepository;

@Service
public class MesaServices {
    private final MesaRepository mesaRepository;

    //inyeccion de dependencias
    public MesaServices(MesaRepository mesaRepository){
        this.mesaRepository = mesaRepository;
    }

    //metodos para crear una nueva mesa
    public MesaResponseDTO CrearMesa(MesaRequestDTO mesaRequestDTO){
        Mesa mesa = new Mesa();
        mesa.setNumero(mesaRequestDTO.getNumero());
        mesa.setCapacidad(mesaRequestDTO.getCapacidad());
        mesa.setEstado(mesaRequestDTO.getEstado());

        //2.guardamos en la base de datos
        Mesa mesaGuradada = mesaRepository.save(mesa);

        //3. convertimos la netidad guradada en la base de datos
        return convertirA_DTO(mesaGuradada);
    }

    //metodos para obtener mesas
    public List<MesaResponseDTO> ObtenerTodasLasMesas(){
        //1. Obtenemos todas las listas de todas las entidades Sede.
        List<Mesa>mesas = mesaRepository.findAll();

        //2. convertimos cada entidad de la lista a su DTO correspondiente
        return mesas.stream()
                .map(this::convertirA_DTO)
                .collect(Collectors.toList());
    }

    //metodo para obtener mesa por id
    public MesaResponseDTO ObtenerMesaPorId(Integer id){
        //1.buscar mesa por id. con el metodo findById
        Mesa mesa = mesaRepository.findById(id)

                //2.si no lo encuentra lanaza nuestra excepcion personalizada
                .orElseThrow(()->new ResourceNotFoundException("Mesa no encontrada con el ID: "+id));
        
        //3.si la encuentro la convierto DTO y la ddevuelve
        return convertirA_DTO(mesa);
    }

    //metodo para actualizar mesa 
    public MesaResponseDTO ActualizarMesa(Integer id, MesaRequestDTO mesaRequestDTO){

        //1.buscar si la mesa que se quiere actualizar exite 
        Mesa mesaExistente = mesaRepository.findById(id)

                //2.si no lo encuentra lanaza nuestra excepcion personalizada
                .orElseThrow(()->new ResourceNotFoundException("Mesa no encontrada con el ID: "+id));

        //2.vamos a actualizar los datos con los DTO
        mesaExistente.setNumero(mesaRequestDTO.getNumero());
        mesaExistente.setCapacidad(mesaRequestDTO.getCapacidad());
        mesaExistente.setEstado(mesaRequestDTO.getEstado());

        //3.guradamos en la base de datos
        Mesa mesaGuardada = mesaRepository.save(mesaExistente);

        //4.convertimos a los DTO
        return convertirA_DTO(mesaGuardada);
    }

    //metodo para eliminar Mesa
    public void EliminarMesa(Integer id){
        //1.verificamos que la mesa exisa
        if(!mesaRepository.existsById(id)){
            throw new ResourceNotFoundException("no se puede eliminar.Mesa no encontrada con el Id: "+id);
        }
        mesaRepository.deleteById(id);
    }

    //creamos el DTO
    private MesaResponseDTO convertirA_DTO(Mesa mesa){
        MesaResponseDTO dto = new MesaResponseDTO();
        dto.setId(mesa.getId());
        dto.setNumero(mesa.getNumero());
        dto.setCapacidad(mesa.getCapacidad());
        dto.setEstado(mesa.getEstado());

        return dto;
    }


    
}
