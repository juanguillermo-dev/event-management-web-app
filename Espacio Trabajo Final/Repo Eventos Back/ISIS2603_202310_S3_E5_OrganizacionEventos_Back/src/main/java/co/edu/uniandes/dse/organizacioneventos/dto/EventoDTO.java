package co.edu.uniandes.dse.organizacioneventos.dto;

import java.util.Date;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EventoDTO {

    private Long id;
    private String nombre;
    private String estadoDeorganizacion;
    private int gastoAproximado;
    private Date fecha;
    private int numInvitados;
    private String imagenURL; 

    private UsuarioDTO usuario;
    private UbicacionDTO ubicacion;
        
}
