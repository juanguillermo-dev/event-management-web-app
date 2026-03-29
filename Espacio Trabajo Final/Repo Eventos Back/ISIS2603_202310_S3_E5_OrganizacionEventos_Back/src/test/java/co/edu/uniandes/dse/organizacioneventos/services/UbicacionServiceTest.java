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

import co.edu.uniandes.dse.organizacioneventos.entities.EventoEntity;
import co.edu.uniandes.dse.organizacioneventos.entities.UbicacionEntity;
import co.edu.uniandes.dse.organizacioneventos.entities.ProveedorEntity;
import co.edu.uniandes.dse.organizacioneventos.exceptions.EntityNotFoundException;
import co.edu.uniandes.dse.organizacioneventos.exceptions.IllegalOperationException;
import uk.co.jemos.podam.api.PodamFactory;
import uk.co.jemos.podam.api.PodamFactoryImpl;

@ExtendWith(SpringExtension.class)
@DataJpaTest
@Transactional
@Import(UbicacionService.class)

public class UbicacionServiceTest {

    @Autowired
    private UbicacionService UbicacionService;

    @Autowired
    private TestEntityManager entityManager;

    private PodamFactory factory = new PodamFactoryImpl();

    private List <ProveedorEntity> proveedorlist = new ArrayList<>();
    private List <EventoEntity> eventolist = new ArrayList<>();
    private List <UbicacionEntity> ubicacionlist = new ArrayList<>();

    @BeforeEach
    void setup(){
        clearData();
        insertData();
    }

    private void clearData() {
        entityManager.getEntityManager().createQuery("delete from ProveedorEntity");
        entityManager.getEntityManager().createQuery("delete from EventoEntity");
        entityManager.getEntityManager().createQuery("delete from UbicacionEntity");
    }

    private void insertData() {
        for (int i = 0; i < 3; i++) {
            ProveedorEntity entity = factory.manufacturePojo(ProveedorEntity.class);
            entityManager.persist(entity);
            proveedorlist.add(entity);
        }
        for (int i = 0; i < 3; i++) {
            EventoEntity entity = factory.manufacturePojo(EventoEntity.class);
            entityManager.persist(entity);
            eventolist.add(entity);
        }
        for (int i = 0; i < 3; i++) {
            UbicacionEntity entity = factory.manufacturePojo(UbicacionEntity.class);
            entity.setEvento(eventolist);;
            entity.setProveedor(proveedorlist.get(i));;
            entityManager.persist(entity);
            ubicacionlist.add(entity);
        }
    }

    @Test
    void TestCreateUbicacion() throws IllegalOperationException {
        UbicacionEntity newUbicacion = factory.manufacturePojo(UbicacionEntity.class);
        newUbicacion.setProveedor(proveedorlist.get(0));
        newUbicacion.setEvento(eventolist);

        UbicacionEntity resultado = UbicacionService.createUbicacion(newUbicacion);

        assertNotNull(resultado);
        UbicacionEntity ubicacion = entityManager.find(UbicacionEntity.class,resultado.getId());
        
        assertEquals(newUbicacion.getId(), ubicacion.getId());
        assertEquals(newUbicacion.getLatitud(), ubicacion.getLatitud());
    }


    @Test
    void TestGetUbicacion() throws EntityNotFoundException{
        UbicacionEntity entity = ubicacionlist.get(0);
        UbicacionEntity resultEntity = UbicacionService.getUbicacion(entity.getId());
        assertNotNull(resultEntity);

        assertEquals(entity.getId(), resultEntity.getId());
        assertEquals(entity.getLatitud(), resultEntity.getLatitud());
    }

    @Test
    void testGetInvalidUbicacion(){
        assertThrows(EntityNotFoundException.class,()->{
                UbicacionService.getUbicacion(0L);
        });
    }

    @Test
    void testUpdateUbicacion() throws EntityNotFoundException, IllegalOperationException {
        UbicacionEntity entity = ubicacionlist.get(0);
        UbicacionEntity pojoEntity = factory.manufacturePojo(UbicacionEntity.class);
        pojoEntity.setId(entity.getId());
        UbicacionService.updateUbicacion(entity.getId(), pojoEntity);

        UbicacionEntity resp = entityManager.find(UbicacionEntity.class, entity.getId());
        
        assertEquals(pojoEntity.getId(), resp.getId());
        assertEquals(pojoEntity.getLatitud(), resp.getLatitud());
    }

    @Test
    void testUpdateUbicacionInvalid() {
        assertThrows(EntityNotFoundException.class, () -> {
                UbicacionEntity pojoEntity = factory.manufacturePojo(UbicacionEntity.class);
                pojoEntity.setId(0L);
                UbicacionService.updateUbicacion(0L, pojoEntity);
        });
    }
    
    @Test
    void testDeleteUbicacion() throws EntityNotFoundException, IllegalOperationException {
        UbicacionEntity entity = ubicacionlist.get(0);
        UbicacionService.deleteUbicacion(entity.getId());
        UbicacionEntity deleted = entityManager.find(UbicacionEntity.class, entity.getId());
        assertNull(deleted);
    }
    
    @Test
    void testDeleteUbicacionInvalid() {
        assertThrows(EntityNotFoundException.class, ()->{
            UbicacionService.deleteUbicacion(0L);
        });
    }


}