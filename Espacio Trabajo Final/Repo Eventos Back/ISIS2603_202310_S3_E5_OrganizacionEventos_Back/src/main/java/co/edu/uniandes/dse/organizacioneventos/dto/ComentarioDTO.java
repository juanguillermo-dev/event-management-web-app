package co.edu.uniandes.dse.organizacioneventos.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ComentarioDTO {

    private Long id;
    private String nombreUsuario;
    private String titulo;
    private String descripcion;
    private int calificacion;
    private ProveedorDTO proveedor;
}
