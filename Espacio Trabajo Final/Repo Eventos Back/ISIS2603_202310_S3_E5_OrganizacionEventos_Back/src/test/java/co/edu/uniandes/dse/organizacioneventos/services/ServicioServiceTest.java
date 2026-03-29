package co.edu.uniandes.dse.organizacioneventos.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import co.edu.uniandes.dse.organizacioneventos.entities.ProveedorEntity;
import co.edu.uniandes.dse.organizacioneventos.entities.ServicioEntity;
import co.edu.uniandes.dse.organizacioneventos.exceptions.EntityNotFoundException;
import co.edu.uniandes.dse.organizacioneventos.exceptions.IllegalOperationException;
import uk.co.jemos.podam.api.PodamFactory;
import uk.co.jemos.podam.api.PodamFactoryImpl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.ArrayList;
import java.util.List;

import javax.transaction.Transactional;

@ExtendWith(SpringExtension.class)
@DataJpaTest
@Transactional
@Import(ServicioService.class)

public class ServicioServiceTest {
    
    @Autowired
    private ServicioService servicioService;

    @Autowired
    private TestEntityManager entityManager;

    private PodamFactory factory = new PodamFactoryImpl();

    private List<ServicioEntity> servicioList = new ArrayList<>();
    private List <ProveedorEntity> proveedorlist = new ArrayList<>();

    @BeforeEach
    void setUp() {
        clearData();
        insertData();
    }

    private void clearData() {
        entityManager.getEntityManager().createQuery("delete from ServicioEntity");
        entityManager.getEntityManager().createQuery("delete from ProveedorEntity");

    }

    private void insertData() {

        for (int i = 0; i < 3; i++) {
            ProveedorEntity proveedorentity = factory.manufacturePojo(ProveedorEntity.class);
            entityManager.persist(proveedorentity);
            proveedorlist.add(proveedorentity);
        }
        

        for (int i=0; i<3; i++){
            
            ServicioEntity servicioEntity = factory.manufacturePojo(ServicioEntity.class);
            servicioEntity.setProveedores(proveedorlist);
            entityManager.persist(servicioEntity);
            servicioList.add(servicioEntity);
        }
    }
    
     
   @Test
    void testCreateServicio() throws  IllegalOperationException{

            ServicioEntity newEntity = factory.manufacturePojo(ServicioEntity.class);
            newEntity.setProveedores(proveedorlist);

            ServicioEntity result = servicioService.createServicio(newEntity);
            assertNotNull(result);

            ServicioEntity entity = entityManager.find(ServicioEntity.class, result.getId());
            
            assertEquals(newEntity.getId(), entity.getId());
            assertEquals(newEntity.getTipoServicio(), entity.getTipoServicio());
            assertEquals(newEntity.getNombre(), entity.getNombre());
            assertEquals(newEntity.getDescripcion(), entity.getDescripcion());
            assertEquals(newEntity.getImagenURL(), entity.getImagenURL());
            assertEquals(newEntity.getPrecio(), entity.getPrecio());
            
    }

    @Test
    void testCrearServicioProveedorEmpty(){
        assertThrows(IllegalOperationException.class, () ->{
            ServicioEntity newEntity = factory.manufacturePojo(ServicioEntity.class);
            ProveedorEntity proveedorEntity = new ProveedorEntity();
            proveedorEntity.setId(0L);
            proveedorlist.add(proveedorEntity);
            newEntity.setProveedores(proveedorlist);

            servicioService.createServicio(newEntity);
        });
    }

    @Test
    void TestGetServicio () throws EntityNotFoundException{
        ServicioEntity entity = servicioList.get(0);
        ServicioEntity resultEntity = servicioService.getServicio(entity.getId());
        assertNotNull(resultEntity);

        assertEquals(entity.getId(), resultEntity.getId());
        assertEquals(entity.getNombre(), resultEntity.getNombre());
        assertEquals(entity.getDescripcion(), resultEntity.getDescripcion());
        assertEquals(entity.getTipoServicio(), resultEntity.getTipoServicio());
        assertEquals(entity.getImagenURL(), resultEntity.getImagenURL());
        assertEquals(entity.getPrecio(), resultEntity.getPrecio());
    }

    @Test
    void testGetInvalidServicio() {
        assertThrows(EntityNotFoundException.class,()->{
                servicioService.getServicio(0L);
        });
    }

    @Test
    void testUpdateServicio() throws EntityNotFoundException, IllegalOperationException {
        ServicioEntity entity = servicioList.get(0);
        ServicioEntity pojoEntity = factory.manufacturePojo(ServicioEntity.class);
        pojoEntity.setId(entity.getId());
        servicioService.updateServicio(entity.getId(), pojoEntity);

        ServicioEntity newSer = entityManager.find(ServicioEntity.class, entity.getId());
        
        assertEquals(pojoEntity.getId(), newSer.getId());
        assertEquals(pojoEntity.getNombre(), newSer.getNombre());
        assertEquals(pojoEntity.getDescripcion(), newSer.getDescripcion());
        assertEquals(pojoEntity.getPrecio(), newSer.getPrecio());
        assertEquals(pojoEntity.getTipoServicio(), newSer.getTipoServicio());
        assertEquals(pojoEntity.getImagenURL(), newSer.getImagenURL());
       
    }

    @Test
    void testUpdateServicioInvalid() {
        assertThrows(EntityNotFoundException.class, () -> {
                ServicioEntity pojoEntity = factory.manufacturePojo(ServicioEntity.class);
                pojoEntity.setId(0L);
                servicioService.updateServicio(0L, pojoEntity);
        });
    }

    @Test
    void testDeleteServicio() throws EntityNotFoundException, IllegalOperationException {
        ServicioEntity entity = servicioList.get(1);
        servicioService.deleteServicio(entity.getId());
        ServicioEntity deleted = entityManager.find(ServicioEntity.class, entity.getId());
        assertNull(deleted);
    }

    @Test
    void testDeleteInvalidServicio() {
        assertThrows(EntityNotFoundException.class, ()->{
            servicioService.deleteServicio(0L);
        });
    }


}


            
    

