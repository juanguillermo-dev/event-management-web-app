package co.edu.uniandes.dse.organizacioneventos.dto;

import java.util.ArrayList;
import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ComentarioDetailDTO {
    private List<ProveedorDTO> proveedor = new ArrayList<>();
}
