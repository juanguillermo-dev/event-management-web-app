package co.edu.uniandes.dse.organizacioneventos.dto;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

public class ProveedorDTO {

    private Long id;
    private String nombre;
    private String descripcion;
    private String tipoProveedor;
    private String imagenUrl;

}
