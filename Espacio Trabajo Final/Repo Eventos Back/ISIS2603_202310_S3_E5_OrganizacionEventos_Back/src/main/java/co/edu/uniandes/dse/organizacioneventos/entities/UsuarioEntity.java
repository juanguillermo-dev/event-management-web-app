package co.edu.uniandes.dse.organizacioneventos.entities;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.Entity;
import javax.persistence.OneToMany;

import lombok.Getter;
import lombok.Setter;
import uk.co.jemos.podam.common.PodamExclude;

@Getter
@Setter
@Entity

public class UsuarioEntity extends BaseEntity{

    private String nombre;
    private String correo;

    @PodamExclude
    @OneToMany(mappedBy = "usuario")
    private List<EventoEntity> eventos = new ArrayList<EventoEntity>();
    
}
