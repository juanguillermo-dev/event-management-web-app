package co.edu.uniandes.dse.organizacioneventos.entities;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.Entity;
import javax.persistence.ManyToOne;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import co.edu.uniandes.dse.organizacioneventos.podam.DateStrategy;

import javax.persistence.ManyToMany;
import lombok.Getter;
import lombok.Setter;
import uk.co.jemos.podam.common.PodamExclude;
import uk.co.jemos.podam.common.PodamStrategyValue;

@Getter
@Setter
@Entity
public class EventoEntity extends BaseEntity {

    private String nombre;
    private String estadoDeorganizacion;
    private int gastoAproximado;

    @Temporal(TemporalType.DATE)
	@PodamStrategyValue(DateStrategy.class)
	private Date fecha;

    private int numInvitados;
    private String imagenURL; 
    

    @PodamExclude
    @ManyToOne
    private UsuarioEntity usuario;

    @PodamExclude
    @ManyToOne
    private UbicacionEntity ubicacion;

    @PodamExclude
    @ManyToMany
    private List<PaqueteEntity> paquetes = new ArrayList<PaqueteEntity>(); 

    @PodamExclude
    @ManyToMany
    private List<ServicioEntity> servicios = new ArrayList<ServicioEntity>();
}


