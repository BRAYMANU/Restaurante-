package com.dafersoft.tesis.tesiss.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import com.dafersoft.tesis.tesiss.dtos.MenuRequestDTO;
import com.dafersoft.tesis.tesiss.dtos.MenuResponseDTO;

import com.dafersoft.tesis.tesiss.entitis.Menu;
import com.dafersoft.tesis.tesiss.exceptions.ResourceNotFoundException;
import com.dafersoft.tesis.tesiss.repositories.MenuRepository;

@Service
public class MenuServices {
    private final MenuRepository menuRepository;

    public MenuServices (MenuRepository menuRepository){
        this.menuRepository = menuRepository;
    }

    //metodo para crear un nuevo menu
    public MenuResponseDTO CrearMenu(MenuRequestDTO menuRequestDTO){
        Menu nuevoMenu = new Menu();
        nuevoMenu.setNombre(menuRequestDTO.getNombre());//lee (obtiene) el nombre que envió el cliente. SET:guarda ese valor en el objeto nuevoMenu que vas a guardar en la base de datos.
        nuevoMenu.setDescripcion(menuRequestDTO.getDescripcion());
        nuevoMenu.setPrecio(menuRequestDTO.getPrecio());
        nuevoMenu.setDisponible(menuRequestDTO.getDisponible());

        Menu MenuGuardado = menuRepository.save(nuevoMenu);
        return convertirA_DTO(MenuGuardado);
    }
    //metodo para obtener todos los menus
    public List<MenuResponseDTO> obtenerTodosLosMenus(){
        List<Menu> menu = menuRepository.findAll();

        return menu.stream()
                .map(this::convertirA_DTO)
                .collect(Collectors.toList());
                
    }

    //metodo para obtener menu por id
    public MenuResponseDTO ObtenerMenuPorId (Integer id){
        //1.busco el menu por el id
        Menu menu = menuRepository.findById(id)
        
        //2.si no lo encuentra lanaza nuestra excepcion personalizada
                .orElseThrow(()->new ResourceNotFoundException("Menu no encontrado con el Id: "+id));

        //3. si la encuentra la convertimos al DTO
        return convertirA_DTO(menu);
    }

    //metodo para actualizar menu 
    public MenuResponseDTO ActualizarMenu(Integer id, MenuRequestDTO menuRequestDTO){
        //1.miro si esta el menu 
        Menu menuExistente = menuRepository.findById(id)

        //2.si no esta, lanzamos nuestra excepcion personalizada
                .orElseThrow(()->new ResourceNotFoundException("menu no encntrado con el Id: "+id));
        
        //3. si se encuentra realizamos los cambios 
        menuExistente.setNombre(menuRequestDTO.getNombre());
        menuExistente.setDescripcion(menuRequestDTO.getDescripcion());
        menuExistente.setPrecio(menuRequestDTO.getPrecio());
        menuExistente.setDisponible(menuRequestDTO.getDisponible());

        //4.guardamos en la base de datos
        Menu menuActualizado = menuRepository.save(menuExistente);

        //5.lo convertimos al DTO
        return convertirA_DTO(menuActualizado);
    }

    //metodo para eliminar menu
    public void EliminarMenu(Integer id){
        //1. Verificamos que el menu Exista
        if(!menuRepository.existsById(id)){
            throw new ResourceNotFoundException("No se puede eliminar. Menu no existe: "+id);
        }
        //2.Si existe la eliminamos
        menuRepository.deleteById(id);
    }

    private MenuResponseDTO convertirA_DTO(Menu menu){
        MenuResponseDTO dto = new MenuResponseDTO();
        dto.setId(menu.getId());
        dto.setNombre(menu.getNombre());
        dto.setDescripcion(menu.getDescripcion());
        dto.setPrecio(menu.getPrecio());
        dto.setDisponible(menu.getDisponible());

        return dto;
        

    }
    
    
}
