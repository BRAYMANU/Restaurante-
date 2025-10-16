package com.dafersoft.tesis.tesiss.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.dafersoft.tesis.tesiss.dtos.cliente.ClienteRequestDTO;
import com.dafersoft.tesis.tesiss.dtos.cliente.ClienteResponseDTO;
import com.dafersoft.tesis.tesiss.entitis.Cliente;
import com.dafersoft.tesis.tesiss.entitis.TipoDescuento;
import com.dafersoft.tesis.tesiss.exceptions.ResourceNotFoundException;
import com.dafersoft.tesis.tesiss.repositories.ClienteRepository;
import com.dafersoft.tesis.tesiss.repositories.TipoDescuentoRepository;

@Service
public class ClienteServices {
    private final ClienteRepository clienteRepository;
    private final TipoDescuentoRepository tipoDescuentoRepository;

    public ClienteServices(ClienteRepository clienteRepository, TipoDescuentoRepository tipoDescuentoRepository){
        this.tipoDescuentoRepository = tipoDescuentoRepository;
        this.clienteRepository =  clienteRepository;
    }

    public ClienteResponseDTO CrearCliente(ClienteRequestDTO clienteRequestDTO){
        //1.buscar la entidad relacionada (tipo descuento)
        TipoDescuento tipoDescuento = tipoDescuentoRepository.findById(clienteRequestDTO.getId_tipo_descuento())
        .orElseThrow(()->new ResourceNotFoundException("tipo de descuento no encontrado con el ID: "+ clienteRequestDTO.getId_tipo_descuento()));

        //2. mapea el DTo a la entidad cliente
        Cliente nuevoCliente = new Cliente();
        nuevoCliente.setNombre(clienteRequestDTO.getNombre());
        nuevoCliente.setApellido(clienteRequestDTO.getApellido());
        nuevoCliente.setDocumento(clienteRequestDTO.getDocumento());
        nuevoCliente.setFecha_nacimiento(clienteRequestDTO.getFecha_nacimiento());
        nuevoCliente.setTelefono(clienteRequestDTO.getTelefono());
        nuevoCliente.setCorreo(clienteRequestDTO.getCorreo());
        nuevoCliente.setDireccion(clienteRequestDTO.getDireccion());

        //3.asignar la entidad relacionada
        nuevoCliente.setTipoDescuento(tipoDescuento);

        //4.guardar el nuevo cliente
        Cliente clienteGuardado = clienteRepository.save(nuevoCliente);

        //5convertir al DTO de respuesta y retornar
        return ConvertirADTO(clienteGuardado);
    }

    public List<ClienteResponseDTO> ObtenerTodosLosClientes(){
        return clienteRepository.findAll().stream()
                .map(this::ConvertirADTO)
                .collect(Collectors.toList());

    }

    private ClienteResponseDTO ConvertirADTO(Cliente cliente){
        ClienteResponseDTO dto = new ClienteResponseDTO();
        dto.setId(cliente.getId());
        dto.setNombre(cliente.getNombre());
        dto.setApellido(cliente.getApellido());
        dto.setDocumento(cliente.getDocumento());
        dto.setFecha_nacimiento(cliente.getFecha_nacimiento());
        dto.setTelefono(cliente.getTelefono());
        dto.setCorreo(cliente.getCorreo());
        dto.setDireccion(cliente.getDireccion());

        //Asignamos el nombre del descueno desde la entidad relacionada

        dto.setTipoDescuentoNombre(cliente.getTipoDescuento().getNombre_descuento());
        return dto;

    }
    
}
