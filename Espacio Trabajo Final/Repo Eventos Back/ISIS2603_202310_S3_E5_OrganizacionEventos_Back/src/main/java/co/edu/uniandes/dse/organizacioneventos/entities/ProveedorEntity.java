package co.edu.uniandes.dse.organizacioneventos.entities;

import javax.persistence.Entity;
import javax.persistence.ManyToMany;

import lombok.Getter;
import lombok.Setter;
import uk.co.jemos.podam.common.PodamExclude;
import javax.persistence.OneToMany;

import java.util.ArrayList;
import java.util.List;


@Getter
@Setter
@Entity //tabla en base de datos
//@PodamExclude //datos para hacer pruebas 
//@ManyToMany //Modela relación de muchos a muchos (un usuario tiene muchas prendas y una prenda puede ser de muchos usuarios)
// 


public class ProveedorEntity extends BaseEntity {
    private String nombre;
    private String descripcion;
    private String tipoProveedor;
    private String imagenUrl;

    @PodamExclude
    @ManyToMany
    private List<ServicioEntity> servicios = new ArrayList<ServicioEntity>();

    @PodamExclude
    @OneToMany(mappedBy = "proveedor")
    private List<UbicacionEntity> ubicaciones = new ArrayList<UbicacionEntity>();
    
    @PodamExclude
    @OneToMany(mappedBy = "proveedor")
    private List<ComentarioEntity> comentarios = new ArrayList<ComentarioEntity>();
}
