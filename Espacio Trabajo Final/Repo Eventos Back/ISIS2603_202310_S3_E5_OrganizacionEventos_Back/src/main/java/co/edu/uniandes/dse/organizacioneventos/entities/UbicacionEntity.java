package co.edu.uniandes.dse.organizacioneventos.entities;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.Entity;
import lombok.Getter;
import lombok.Setter;
import uk.co.jemos.podam.common.PodamExclude;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;

@Getter
@Setter
@Entity
public class UbicacionEntity extends BaseEntity {

    private float longitud;
    private float latitud;

    @PodamExclude
    @ManyToOne
    private ProveedorEntity proveedor;

    @PodamExclude
    @OneToMany(mappedBy = "ubicacion")
    private List<EventoEntity> evento = new ArrayList<EventoEntity>();

    
}

 