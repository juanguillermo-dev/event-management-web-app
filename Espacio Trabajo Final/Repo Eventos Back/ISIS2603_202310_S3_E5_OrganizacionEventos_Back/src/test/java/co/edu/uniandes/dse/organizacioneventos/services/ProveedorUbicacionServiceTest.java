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
import co.edu.uniandes.dse.organizacioneventos.entities.UbicacionEntity;
import co.edu.uniandes.dse.organizacioneventos.exceptions.EntityNotFoundException;
import co.edu.uniandes.dse.organizacioneventos.exceptions.IllegalOperationException;
import co.edu.uniandes.dse.organizacioneventos.services.ProveedorService;
import co.edu.uniandes.dse.organizacioneventos.services.ProveedorUbicacionService;
import uk.co.jemos.podam.api.PodamFactory;
import uk.co.jemos.podam.api.PodamFactoryImpl;

@ExtendWith(SpringExtension.class)
@DataJpaTest
@Transactional
@Import({ ProveedorService.class, ProveedorUbicacionService.class })
public class ProveedorUbicacionServiceTest {

    @Autowired
    private ProveedorUbicacionService proveedorUbicacionService;

    @Autowired
    private TestEntityManager entityManager;

	private PodamFactory factory = new PodamFactoryImpl();

    private List<ProveedorEntity> proveedoresList = new ArrayList<>();

    private List<UbicacionEntity> ubicacionList = new ArrayList<>();

    @BeforeEach
	void setUp() {
		clearData();
		insertData();
	}

    private void clearData() {
		entityManager.getEntityManager().createQuery("delete from ProveedorEntity").executeUpdate();
		entityManager.getEntityManager().createQuery("delete from UbicacionEntity").executeUpdate();
	}

    private void insertData() {
		for (int i = 0; i < 3; i++) {
            UbicacionEntity ubicacion = factory.manufacturePojo(UbicacionEntity.class);
            entityManager.persist(ubicacion);
            ubicacionList.add(ubicacion);
		}

		for (int i = 0; i < 3; i++) {
            ProveedorEntity entity = factory.manufacturePojo(ProveedorEntity.class);
            entityManager.persist(entity);
            proveedoresList.add(entity);
            if(i==0){
                ubicacionList.get(i).setProveedor(entity);
                entity.getUbicaciones().add(ubicacionList.get(i));
            }
		
		}
	}

    @Test
    void testAddUbicacion() throws EntityNotFoundException{
        ProveedorEntity entity = proveedoresList.get(0);
        UbicacionEntity ubicacionEntity = ubicacionList.get(1);
        UbicacionEntity response = proveedorUbicacionService.addUbicacionToProveedor(ubicacionEntity.getId(),entity.getId());

        assertNotNull(response);
        assertEquals(ubicacionEntity.getId(),response.getId());
    }

    @Test
    void testAddInvalidUbicacion() throws EntityNotFoundException{
        assertThrows(EntityNotFoundException.class, ()->{
            ProveedorEntity entity = proveedoresList.get(0);
            proveedorUbicacionService.addUbicacionToProveedor(0L,entity.getId());
        });
    }
    @Test
    void testAddUbicacionInvalidPorveedor(){
        assertThrows(EntityNotFoundException.class, ()->{
            UbicacionEntity ubicacionEntity = ubicacionList.get(1);
            proveedorUbicacionService.addUbicacionToProveedor(ubicacionEntity.getId(),0L);
        });
    }
    @Test
    void testGetUbicaciones() throws EntityNotFoundException{
        List<UbicacionEntity> list = proveedorUbicacionService.getUbicaciones(proveedoresList.get(0).getId());
        assertEquals(1, list.size());
    }
    @Test
    void testGetUbicacionesInvalidProveedor(){
        assertThrows(EntityNotFoundException.class, ()->{
            proveedorUbicacionService.getUbicaciones(0L);
        });
    }
    @Test
    void testGetUbicacion() throws EntityNotFoundException, IllegalOperationException{
        ProveedorEntity entity = proveedoresList.get(0);
        UbicacionEntity ubicacionEntity = ubicacionList.get(0);
        UbicacionEntity response = proveedorUbicacionService.getUbicacion(entity.getId(), ubicacionEntity.getId());

        assertEquals(ubicacionEntity.getId(),response.getId());
        assertEquals(ubicacionEntity.getProveedor(), response.getProveedor());
        assertEquals(ubicacionEntity.getLatitud(), response.getLatitud());
        assertEquals(ubicacionEntity.getLongitud(), response.getLongitud());
    }
    @Test
    void testGetUbicacionInvalidProveedor(){
        assertThrows(EntityNotFoundException.class,()->{
            UbicacionEntity ubicacionEntity = ubicacionList.get(0);
            proveedorUbicacionService.getUbicacion(0L,ubicacionEntity.getId());
        });
    }
    @Test
    void testGetInvalidUbicacion(){
        assertThrows(EntityNotFoundException.class,()->{
            ProveedorEntity entity = proveedoresList.get(0);
            proveedorUbicacionService.getUbicacion(entity.getId(), 0L);
        });
    }
    @Test
    void testReplaceUbicaciones() throws EntityNotFoundException{
        ProveedorEntity entity = proveedoresList.get(0);
        List<UbicacionEntity> list = ubicacionList.subList(1,3);
        proveedorUbicacionService.replaceUbicaciones(entity.getId(), list);

        for (UbicacionEntity ubicacion :list){
            UbicacionEntity u = entityManager.find(UbicacionEntity.class, ubicacion.getId());
            assertTrue(u.getProveedor().equals(entity));
        }
    }
    @Test
    void testReplaceInvalidUbicaciones(){
        assertThrows(EntityNotFoundException.class,()->{
            ProveedorEntity entity = proveedoresList.get(0);

            List<UbicacionEntity> ubicaciones = new ArrayList<>();

            UbicacionEntity newUbicacion = factory.manufacturePojo(UbicacionEntity.class);
            newUbicacion.setId(0L);
            ubicaciones.add(newUbicacion);

            proveedorUbicacionService.replaceUbicaciones(entity.getId(),ubicaciones);
        });
    }
    @Test
    void testReplaceUbicacionesInvalidProveedor() throws EntityNotFoundException{
        assertThrows(EntityNotFoundException.class, ()->{
            List<UbicacionEntity> list = ubicacionList.subList(1,3);
            proveedorUbicacionService.replaceUbicaciones(0L, list);
        });
    }
    @Test
    void testRemoveUbicacion() throws EntityNotFoundException, IllegalOperationException{
        UbicacionEntity ubicacionEntity = ubicacionList.get(0);
        proveedorUbicacionService.removeUbicacion(proveedoresList.get(0).getId(), ubicacionEntity.getId());
        List<UbicacionEntity> ubicacionEntities = proveedorUbicacionService.getUbicaciones(proveedoresList.get(0).getId());
        assertFalse(ubicacionEntities.contains(ubicacionEntity));
    }

    
    @Test
    void testRemoveInvalidUbicacion(){
        assertThrows(EntityNotFoundException.class, ()->{
            proveedorUbicacionService.removeUbicacion(proveedoresList.get(0).getId(), 0L);
        });
    }

    @Test
    void testRemoveInvalidProveedor(){
        assertThrows(EntityNotFoundException.class, ()->{
            UbicacionEntity ubicacionEntity = ubicacionList.get(0);
            proveedorUbicacionService.removeUbicacion(0L, ubicacionEntity.getId());
        });
    }


    

}
