package co.edu.uniandes.dse.organizacioneventos.dto;


import java.util.ArrayList;
import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

public class ServicioDetailDTO extends ServicioDTO {

    private List<ProveedorDTO> proveedores=new ArrayList<>();
    private List<PaqueteDTO> paquetes=new ArrayList<>();
}
