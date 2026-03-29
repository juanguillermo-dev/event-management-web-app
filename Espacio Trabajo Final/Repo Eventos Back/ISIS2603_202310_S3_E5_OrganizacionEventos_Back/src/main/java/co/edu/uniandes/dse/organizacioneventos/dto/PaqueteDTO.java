package co.edu.uniandes.dse.organizacioneventos.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PaqueteDTO {

    private Long id;
    public String nombre;
    private String imagenURL;
    private double precio;
}
