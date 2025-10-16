package com.dafersoft.tesis.tesiss.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.dafersoft.tesis.tesiss.entitis.TipoDescuento;
import com.dafersoft.tesis.tesiss.repositories.TipoDescuentoRepository;

@Component //le dice a spring que gestione esta clace
public class DataLoader implements CommandLineRunner {
    private final TipoDescuentoRepository tipoDescuentoRepository;

    public DataLoader(TipoDescuentoRepository tipoDescuentoRepository){
        this.tipoDescuentoRepository = tipoDescuentoRepository;
    }

    @Override
    public void run(String...args) throws Exception{
        //Este codigo se ejecuta una vex que la palicacion inicie
        if (tipoDescuentoRepository.count() == 0){
            TipoDescuento general = new TipoDescuento();
            general.setNombre_descuento("General");
            general.setPorcentaje_descuento(0.0);

            TipoDescuento estudiante = new TipoDescuento();
            estudiante.setNombre_descuento("Estudiante");
            estudiante.setPorcentaje_descuento(15.5);

            tipoDescuentoRepository.save(general);
            tipoDescuentoRepository.save(estudiante);
            System.out.println("Tipos de descuentos cargados en la base de datos");
        }
    }
    
}
