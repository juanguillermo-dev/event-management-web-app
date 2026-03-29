

package co.edu.uniandes.dse.organizacioneventos.services;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;

import javax.transaction.Transactional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import co.edu.uniandes.dse.organizacioneventos.entities.PaqueteEntity;
import co.edu.uniandes.dse.organizacioneventos.entities.ServicioEntity;
import co.edu.uniandes.dse.organizacioneventos.entities.EventoEntity;
import co.edu.uniandes.dse.organizacioneventos.exceptions.EntityNotFoundException;
import co.edu.uniandes.dse.organizacioneventos.exceptions.IllegalOperationException;
import uk.co.jemos.podam.api.PodamFactory;
import uk.co.jemos.podam.api.PodamFactoryImpl;

@ExtendWith(SpringExtension.class)
@DataJpaTest
@Transactional
@Import(PaqueteService.class)

public class PaqueteServiceTest {

    @Autowired          
    private PaqueteService paqueteService;
        
    @Autowired
    private TestEntityManager entityManager;
        
    private PodamFactory factory = new PodamFactoryImpl();

    private List <PaqueteEntity> paquetesList = new ArrayList<>();
    private List <ServicioEntity> serviciosList = new ArrayList<>();
    private List <EventoEntity> eventosList = new ArrayList<>();

        
    @BeforeEach
    void setUp(){
        clearData();
        insertData();
    }
        
    private void clearData() {
        entityManager.getEntityManager().createQuery("delete from PaqueteEntity"); 
        entityManager.getEntityManager().createQuery("delete from ServicioEntity");    
        entityManager.getEntityManager().createQuery("delete from EventoEntity");
    }
        
    


    private void insertData() {

        for (int i = 0; i < 3; i++) {
            ServicioEntity entity = factory.manufacturePojo(ServicioEntity.class);
            entityManager.persist(entity);
            serviciosList.add(entity);
        }

        for (int i = 0; i < 3; i++) {
            EventoEntity entity = factory.manufacturePojo(EventoEntity.class);
            entityManager.persist(entity);
            eventosList.add(entity);
        }

        for (int i = 0; i < 3; i++) {
            PaqueteEntity entity = factory.manufacturePojo(PaqueteEntity.class);
            entity.setServicios(serviciosList);
            entity.setEventos(eventosList);
            entityManager.persist(entity);
            paquetesList.add(entity);
        }

    }






    @Test
    void testCreatePaquete() throws IllegalOperationException, EntityNotFoundException{

        PaqueteEntity entity = factory.manufacturePojo(PaqueteEntity.class);
        entity.setServicios(serviciosList);

        PaqueteEntity result = paqueteService.createPaquete(entity);
        assertNotNull(result);

        PaqueteEntity entity2 = entityManager.find(PaqueteEntity.class, result.getId());

        assertEquals(entity.getId(), entity2.getId());
        assertEquals(entity.getNombre(), entity2.getNombre());
        assertEquals(entity.getImagenURL(), entity2.getImagenURL());
        assertEquals(entity.getPrecio(), entity2.getPrecio());

    }

    @Test
    void testCreatePaqueteServiciosNull(){
        assertThrows(IllegalOperationException.class, () ->{
            PaqueteEntity newEntity = factory.manufacturePojo(PaqueteEntity.class);
            newEntity.setServicios(null);
            paqueteService.createPaquete(newEntity);
        });
    }
    
    @Test
    void TestGetPaquete () throws EntityNotFoundException{
        PaqueteEntity entity = paquetesList.get(0);
        PaqueteEntity resultEntity = paqueteService.getPaquete(entity.getId());
        assertNotNull(resultEntity);

        assertEquals(entity.getId(), resultEntity.getId());
        assertEquals(entity.getNombre(), resultEntity.getNombre());
        assertEquals(entity.getImagenURL(), resultEntity.getImagenURL());
        assertEquals(entity.getPrecio(), resultEntity.getPrecio());
    }

    @Test
    void testGetInvalidPaquete(){
        assertThrows(EntityNotFoundException.class,()->{
                paqueteService.getPaquete(0L);
        });
    }

    @Test
    void testUpdatePaquete() throws EntityNotFoundException, IllegalOperationException {
        PaqueteEntity entity = paquetesList.get(0);
        PaqueteEntity pojoEntity = factory.manufacturePojo(PaqueteEntity.class);
        pojoEntity.setId(entity.getId());
        paqueteService.updatePaquete(entity.getId(), pojoEntity);

        PaqueteEntity resp = entityManager.find(PaqueteEntity.class, entity.getId());
        
        assertEquals(pojoEntity.getId(), resp.getId());
        assertEquals(pojoEntity.getNombre(), resp.getNombre());
        assertEquals(entity.getImagenURL(), resp.getImagenURL());
        assertEquals(entity.getPrecio(), resp.getPrecio());
    }



    @Test
    void testUpdatePaqueteInvalid() {
        assertThrows(EntityNotFoundException.class, () -> {
                PaqueteEntity pojoEntity = factory.manufacturePojo(PaqueteEntity.class);
                pojoEntity.setId(0L);
                paqueteService.updatePaquete(0L, pojoEntity);
        });
    }

    @Test
    void testDeletePaquete() throws EntityNotFoundException, IllegalOperationException {
        PaqueteEntity entity = paquetesList.get(0);
        paqueteService.deletePaquete(entity.getId());
        PaqueteEntity deleted = entityManager.find(PaqueteEntity.class, entity.getId());
        assertNull(deleted);
    }

    @Test
    void testDeleteInvalidPaquete() {
        assertThrows(EntityNotFoundException.class, ()->{
            paqueteService.deletePaquete(0L);
        });
    }
}


