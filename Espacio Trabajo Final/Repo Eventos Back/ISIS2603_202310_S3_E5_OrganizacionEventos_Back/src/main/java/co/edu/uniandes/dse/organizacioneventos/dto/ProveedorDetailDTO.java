package co.edu.uniandes.dse.organizacioneventos.dto;

import java.util.ArrayList;
import java.util.List;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

public class ProveedorDetailDTO extends ProveedorDTO {

    private List<ServicioDTO> servicios=new ArrayList<>();
    private List<ComentarioDTO> comentarios = new ArrayList<>();
    private List<UbicacionDTO> sucursales = new ArrayList<>(); 
}
