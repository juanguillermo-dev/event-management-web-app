package co.edu.uniandes.dse.organizacioneventos.entities;

import javax.persistence.Entity;
import javax.persistence.ManyToMany;

import lombok.Getter;
import lombok.Setter;
import uk.co.jemos.podam.common.PodamExclude;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity

public class ServicioEntity extends BaseEntity {

    private String nombre;
    private String tipoServicio;
    private Integer precio;
    private String descripcion;
    private String imagenURL; 

    @PodamExclude
    @ManyToMany(mappedBy = "servicios")
    private List<EventoEntity> eventos = new ArrayList<EventoEntity>();

    @PodamExclude
    @ManyToMany(mappedBy = "servicios")
    private List<PaqueteEntity> paquetes = new ArrayList<PaqueteEntity>();
 
    @PodamExclude
    @ManyToMany(mappedBy = "servicios")
    private List <ProveedorEntity> proveedores=new ArrayList<ProveedorEntity>();

    }

    
