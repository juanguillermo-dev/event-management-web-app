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

import co.edu.uniandes.dse.organizacioneventos.entities.ProveedorEntity;
import co.edu.uniandes.dse.organizacioneventos.exceptions.EntityNotFoundException;
import co.edu.uniandes.dse.organizacioneventos.entities.UbicacionEntity;
import uk.co.jemos.podam.api.PodamFactory;
import uk.co.jemos.podam.api.PodamFactoryImpl;


@ExtendWith(SpringExtension.class)
@DataJpaTest
@Transactional
@Import(UbicacionProveedorService.class)
public class UbicacionProveedorServiceTest {

    private PodamFactory factory = new PodamFactoryImpl();

    @Autowired
    private UbicacionProveedorService ubicacionProveedorService;

    @Autowired
    private TestEntityManager entityManager;

    private List<ProveedorEntity> proveedoresList = new ArrayList<>();
    private List<UbicacionEntity> ubicacionesList = new ArrayList<>();

    @BeforeEach
    void setUp(){
        clearData();
        insertData();
    }

    private void clearData() {
        entityManager.getEntityManager().createQuery("delete from UbicacionEntity").executeUpdate();
        entityManager.getEntityManager().createQuery("delete from ProveedorEntity").executeUpdate();
    }

    private void insertData() {
        for (int i = 0; i < 3; i++) {
            UbicacionEntity ubicacion = factory.manufacturePojo(UbicacionEntity.class);

            entityManager.persist(ubicacion);
            ubicacionesList.add(ubicacion);
        }
        for (int i = 0; i < 3; i++) {
            ProveedorEntity proveedor = factory.manufacturePojo(ProveedorEntity.class);

            entityManager.persist(proveedor);
            proveedoresList.add(proveedor);
            if (i == 0)
                ubicacionesList.get(i).setProveedor(proveedor);
        }
    }

    @Test
    void testAddUbicacionToProveedor() throws EntityNotFoundException{
        ProveedorEntity entity = proveedoresList.get(0);
        UbicacionEntity ubicacionEntity = ubicacionesList.get(0);
        ProveedorEntity response = ubicacionProveedorService.addUbicacionToProveedor(entity.getId(), ubicacionEntity.getId());

        assertNotNull(response);
        assertEquals(entity.getId(), response.getId());
    }


    @Test
    void testAddInvalidProveedor() {
        assertThrows(EntityNotFoundException.class, () -> {
            UbicacionEntity prizeEntity = ubicacionesList.get(1);
            ubicacionProveedorService.addUbicacionToProveedor(0L, prizeEntity.getId());
        });
    }
    @Test
    void testAddUbicacionInvalidProveedor(){
        assertThrows(EntityNotFoundException.class, () -> {
            ProveedorEntity entity = proveedoresList.get(0);
            ubicacionProveedorService.addUbicacionToProveedor(entity.getId(), 0L);
        });
    }

    @Test
    void testGetProveedor() throws EntityNotFoundException {
        UbicacionEntity entity = ubicacionesList.get(0);
        ProveedorEntity resultEntity = ubicacionProveedorService.getProveedorDeUnaUbicacion(entity.getId());
        assertNotNull(resultEntity);
        assertEquals(entity.getProveedor().getId(), resultEntity.getId());
    }

    @Test
    void testGetProveedorInvalidUbicacion () throws EntityNotFoundException {
        assertThrows(EntityNotFoundException.class, () -> {
            ubicacionProveedorService.getProveedorDeUnaUbicacion(0L);
        });
    }

    @Test
    void testGetProveedorNotUbicacion() throws EntityNotFoundException {
        assertThrows(EntityNotFoundException.class, () -> {
            UbicacionEntity ubicacion = ubicacionesList.get(1);
            ubicacionProveedorService.getProveedorDeUnaUbicacion(ubicacion.getId());
        });
    }

    @Test
    void testCambiarProveedorDeUbicacion() throws EntityNotFoundException {
        ProveedorEntity entity = proveedoresList.get(0);
        ubicacionProveedorService.cambiarProveedorDeUbicacion(ubicacionesList.get(0).getId(), entity.getId());

        UbicacionEntity ubicacion = entityManager.find(UbicacionEntity.class, ubicacionesList.get(0).getId());
        assertTrue(ubicacion.getProveedor().getId() == entity.getId());
    }

    @Test
    void testReplaceInvalidProveedor(){
        assertThrows(EntityNotFoundException.class, () -> {
            ubicacionProveedorService.cambiarProveedorDeUbicacion(ubicacionesList.get(1).getId(), 0L);
        });
    }

    @Test
    public void testRemoveUbicacion() throws EntityNotFoundException {
        ubicacionProveedorService.quitarleProveedorAUbicacion(ubicacionesList.get(0).getId());
        UbicacionEntity ubicacion = entityManager.find(UbicacionEntity.class, ubicacionesList.get(0).getId());
        assertNull(ubicacion.getProveedor());
    }

    @Test
    public void testRemoveInvalidUbicacion(){
        assertThrows(EntityNotFoundException.class, ()->{
            ubicacionProveedorService.quitarleProveedorAUbicacion(0L);
        });
    }







}