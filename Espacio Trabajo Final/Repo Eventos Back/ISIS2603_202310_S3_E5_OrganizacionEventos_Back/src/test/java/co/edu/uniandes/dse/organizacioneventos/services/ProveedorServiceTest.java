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

import co.edu.uniandes.dse.organizacioneventos.entities.ServicioEntity;
import co.edu.uniandes.dse.organizacioneventos.entities.UbicacionEntity;
import co.edu.uniandes.dse.organizacioneventos.entities.ProveedorEntity;
import co.edu.uniandes.dse.organizacioneventos.exceptions.EntityNotFoundException;
import co.edu.uniandes.dse.organizacioneventos.exceptions.IllegalOperationException;
import uk.co.jemos.podam.api.PodamFactory;
import uk.co.jemos.podam.api.PodamFactoryImpl;

@ExtendWith(SpringExtension.class)
@DataJpaTest
@Transactional
@Import(ProveedorService.class)

public class ProveedorServiceTest {

    @Autowired
    private ProveedorService proveedorService;

    @Autowired
    private TestEntityManager entityManager;

    private PodamFactory factory = new PodamFactoryImpl();

    private List <ProveedorEntity> proveedorlist = new ArrayList<>();
    private List <ServicioEntity> serviciolist = new ArrayList<>();
    private List <UbicacionEntity> ubicacionlist = new ArrayList<>();

    @BeforeEach
    void setup(){
        clearData();
        insertData();
    }

    private void clearData() {
        entityManager.getEntityManager().createQuery("delete from ProveedorEntity");
        entityManager.getEntityManager().createQuery("delete from ServicioEntity");
        entityManager.getEntityManager().createQuery("delete from UbicacionEntity");
    }

    private void insertData() {
        for (int i = 0; i < 3; i++) {
            ServicioEntity entity = factory.manufacturePojo(ServicioEntity.class);
            entityManager.persist(entity);
            serviciolist.add(entity);
        }
        for (int i = 0; i < 3; i++) {
            UbicacionEntity entity = factory.manufacturePojo(UbicacionEntity.class);
            entityManager.persist(entity);
            ubicacionlist.add(entity);
        }
        for (int i = 0; i < 3; i++) {
            ProveedorEntity entity = factory.manufacturePojo(ProveedorEntity.class);
            entity.setServicios(serviciolist);
            entity.setUbicaciones(ubicacionlist);
            entityManager.persist(entity);
            proveedorlist.add(entity);
        }
    }

    @Test
    void testCreateProveedor() throws IllegalOperationException{

        ProveedorEntity entity = factory.manufacturePojo(ProveedorEntity.class);
        entity.setUbicaciones(ubicacionlist);

        ProveedorEntity result = proveedorService.createProveedor(entity);
        assertNotNull(result);

        ProveedorEntity entity2 = entityManager.find(ProveedorEntity.class, result.getId());

        assertEquals(entity.getId(), entity2.getId());
        assertEquals(entity.getNombre(), entity2.getNombre());
        assertEquals(entity.getDescripcion(), entity2.getDescripcion());
        assertEquals(entity.getTipoProveedor(), entity2.getTipoProveedor());
        assertEquals(entity.getImagenUrl(), entity2.getImagenUrl());

    }

    @Test
    void testCreateProveedorUbicacionNull(){
        assertThrows(IllegalOperationException.class, () ->{
            ProveedorEntity newEntity = factory.manufacturePojo(ProveedorEntity.class);
            newEntity.setUbicaciones(null);
            proveedorService.createProveedor(newEntity);
        });
    }
    
    @Test
    void TestGetProveedor () throws EntityNotFoundException{
        ProveedorEntity entity = proveedorlist.get(0);
        ProveedorEntity resultEntity = proveedorService.getProveedor(entity.getId());
        assertNotNull(resultEntity);

        assertEquals(entity.getId(), resultEntity.getId());
        assertEquals(entity.getNombre(), resultEntity.getNombre());
        assertEquals(entity.getDescripcion(), resultEntity.getDescripcion());
        assertEquals(entity.getTipoProveedor(), resultEntity.getTipoProveedor());
        assertEquals(entity.getImagenUrl(), resultEntity.getImagenUrl());
    }

    @Test
    void testGetInvalidProveedor(){
        assertThrows(EntityNotFoundException.class,()->{
                proveedorService.getProveedor(0L);
        });
    }

    @Test
    void testUpdateProveedor() throws EntityNotFoundException, IllegalOperationException {
        ProveedorEntity entity = proveedorlist.get(0);
        ProveedorEntity pojoEntity = factory.manufacturePojo(ProveedorEntity.class);
        pojoEntity.setId(entity.getId());
        proveedorService.updateProveedor(entity.getId(), pojoEntity);

        ProveedorEntity resp = entityManager.find(ProveedorEntity.class, entity.getId());
        
        assertEquals(pojoEntity.getId(), resp.getId());
        assertEquals(pojoEntity.getNombre(), resp.getNombre());
        assertEquals(pojoEntity.getDescripcion(), resp.getDescripcion());
        assertEquals(pojoEntity.getTipoProveedor(), resp.getTipoProveedor());
        assertEquals(pojoEntity.getImagenUrl(), resp.getImagenUrl());
    }
    @Test
    void testUpdateProveedorInvalid() {
        assertThrows(EntityNotFoundException.class, () -> {
                ProveedorEntity pojoEntity = factory.manufacturePojo(ProveedorEntity.class);
                pojoEntity.setId(0L);
                proveedorService.updateProveedor(0L, pojoEntity);
        });
    }
    @Test
    void testDeleteProveedor() throws EntityNotFoundException, IllegalOperationException {
        ProveedorEntity entity = proveedorlist.get(0);
        proveedorService.deleteProveedor(entity.getId());
        ProveedorEntity deleted = entityManager.find(ProveedorEntity.class, entity.getId());
        assertNull(deleted);
    }
    @Test
    void testDeleteInvalidProveedor() {
        assertThrows(EntityNotFoundException.class, ()->{
            proveedorService.deleteProveedor(0L);
        });
    }
}

   