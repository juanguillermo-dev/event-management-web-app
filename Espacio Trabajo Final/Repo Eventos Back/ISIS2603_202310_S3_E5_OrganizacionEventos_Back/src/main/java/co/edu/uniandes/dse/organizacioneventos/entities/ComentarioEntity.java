package co.edu.uniandes.dse.organizacioneventos.entities;

import javax.persistence.Entity;
import javax.persistence.ManyToOne;

import lombok.Getter;
import lombok.Setter;
import uk.co.jemos.podam.common.PodamExclude;


@Getter
@Setter


@Entity
public class ComentarioEntity extends BaseEntity {
    private String nombreUsuario;
    private String titulo;
    private String descripcion;
    private int calificacion;

    @PodamExclude
    @ManyToOne
    private ProveedorEntity proveedor;    
}