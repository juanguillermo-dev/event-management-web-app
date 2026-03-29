package co.edu.uniandes.dse.organizacioneventos.dto;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ServicioDTO {

    private Long id;
    private String nombre;
    private String tipoServicio;
    private Integer precio;
    private String descripcion;
    private String imagenURL;

}


