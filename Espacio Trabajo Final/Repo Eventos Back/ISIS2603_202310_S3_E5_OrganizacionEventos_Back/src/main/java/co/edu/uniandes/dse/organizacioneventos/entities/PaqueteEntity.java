package co.edu.uniandes.dse.organizacioneventos.entities;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.Entity;
import javax.persistence.ManyToMany;

import lombok.Getter;
import lombok.Setter;
import uk.co.jemos.podam.common.PodamExclude;

@Getter
@Setter
@Entity


public class PaqueteEntity extends BaseEntity{

    public String nombre;
    private String imagenURL;
    private double precio;
    
    
    @PodamExclude
    @ManyToMany(mappedBy = "paquetes")
    private List<EventoEntity> eventos = new ArrayList<EventoEntity>();

    @PodamExclude
    @ManyToMany
    private List<ServicioEntity> servicios = new ArrayList<ServicioEntity>();
    

    
}

