package co.edu.uniandes.dse.organizacioneventos.dto;

import java.util.ArrayList;
import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PaqueteDetailDTO extends PaqueteDTO{

    //private List<EventoDTO> eventos = new ArrayList<>();
    private List<ServicioDTO> servicios = new ArrayList<>();
    
}
