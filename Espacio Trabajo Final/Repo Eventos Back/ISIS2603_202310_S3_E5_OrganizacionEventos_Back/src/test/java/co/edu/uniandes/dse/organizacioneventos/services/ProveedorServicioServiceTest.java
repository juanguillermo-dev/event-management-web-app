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

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;

import javax.transaction.Transactional;

@ExtendWith(SpringExtension.class)
@DataJpaTest
@Transactional
@Import(ProveedorServicioService.class)
public class ProveedorServicioServiceTest {
    @Autowired
    private ProveedorServicioService proveedorServicioService;
    @Autowired
    private TestEntityManager entityManager;
    private PodamFactory factory = new PodamFactoryImpl();
    private ProveedorEntity proveedor = new ProveedorEntity();
    private List<ServicioEntity> servicioList = new ArrayList<>();

    @BeforeEach
    void setUp() {
        clearData();
        insertData();
    }
    private void clearData() {
        entityManager.clear();
        entityManager.getEntityManager().createQuery("delete from ProveedorEntity").executeUpdate();
        entityManager.getEntityManager().createQuery("delete from ServicioEntity").executeUpdate();
    }

    private void insertData() {
        proveedor = factory.manufacturePojo(ProveedorEntity.class);
        entityManager.persist(proveedor);
        for (int i = 0; i < 3; i++) {
            ServicioEntity servicio = factory.manufacturePojo(ServicioEntity.class);
            entityManager.persist(servicio);
            servicio.getProveedores().add(proveedor);
            servicioList.add(servicio);
            proveedor.getServicios().add(servicio);

        }
    }

    @Test
    void testAddServicio() throws EntityNotFoundException, IllegalOperationException{
        ProveedorEntity newProveedor = factory.manufacturePojo(ProveedorEntity.class);
        entityManager.persist(newProveedor);

        ServicioEntity newServicio = factory.manufacturePojo(ServicioEntity.class);
        entityManager.persist(newServicio);

        proveedorServicioService.addServicio(newProveedor.getId(), newServicio.getId());

        ServicioEntity lastServicio = proveedorServicioService.getServicio(newProveedor.getId(), newServicio.getId());
        assertEquals(newServicio.getId(), lastServicio.getId());
        assertEquals(newServicio.getNombre(), lastServicio.getNombre());
        assertEquals(newServicio.getDescripcion(), lastServicio.getDescripcion());
        assertEquals(newServicio.getPrecio(), lastServicio.getPrecio());

    }

    @Test
    void testAddInvalidServicio(){
        assertThrows(EntityNotFoundException.class, () ->{
            ProveedorEntity newProveedor = factory.manufacturePojo(ProveedorEntity.class);
            newProveedor.setServicios(new ArrayList<>());
            entityManager.persist(newProveedor);
            proveedorServicioService.addServicio(newProveedor.getId(), 0L);
        });
        }

    @Test
    void testAddServicioInvalidProveedor() throws EntityNotFoundException, IllegalOperationException{
        assertThrows(EntityNotFoundException.class, () ->{
            ServicioEntity newServicio = factory.manufacturePojo(ServicioEntity.class);
            entityManager.persist(newServicio);
            proveedorServicioService.addServicio(0L, newServicio.getId());
        });
    }

    @Test
    void testGetServicios() throws EntityNotFoundException{
        List<ServicioEntity> servicioEntities = proveedorServicioService.getServicios(proveedor.getId());
        assertEquals(servicioList.size(), servicioEntities.size());
        for (int i = 0; i < servicioList.size(); i++) {
            assertTrue(servicioEntities.contains(servicioList.get(i)));
        }
    }
    @Test
    void testGetServiciosInvalidProveedor(){
        assertThrows(EntityNotFoundException.class, () ->{
            proveedorServicioService.getServicios(0L);
        });
    }
    @Test
    void testGetServicio() throws EntityNotFoundException, IllegalOperationException{
        ServicioEntity servicioEntity = servicioList.get(0);
        ServicioEntity servicio = proveedorServicioService.getServicio(proveedor.getId(), servicioEntity.getId());
        assertNotNull(servicio);

        assertEquals(servicioEntity.getId(), servicio.getId());
        assertEquals(servicioEntity.getNombre(), servicio.getNombre());
        assertEquals(servicioEntity.getDescripcion(), servicio.getDescripcion());
        assertEquals(servicioEntity.getPrecio(), servicio.getPrecio());
    }
    @Test
    void testGetInvalidServicio()  {
        assertThrows(EntityNotFoundException.class, ()->{
            proveedorServicioService.getServicio(proveedor.getId(), 0L);
        });
    }
    @Test
    void testGetServicioInvalidProveedor() {
        assertThrows(EntityNotFoundException.class, ()->{
            ServicioEntity servicioEntity = servicioList.get(0);
            proveedorServicioService.getServicio(0L, servicioEntity.getId());
        });
    }

    @Test
    void testGetNotAssociatedServicio(){
        assertThrows (IllegalOperationException.class, ()->{
            ProveedorEntity newProveedor = factory.manufacturePojo(ProveedorEntity.class);
            entityManager.persist(newProveedor);
            ServicioEntity newServicio = factory.manufacturePojo(ServicioEntity.class);
            entityManager.persist(newServicio);
            proveedorServicioService.getServicio(newProveedor.getId(), newServicio.getId());
        });
        }

    @Test
    void testReplaceServicios() throws EntityNotFoundException{
        List<ServicioEntity> nuevaLista = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            ServicioEntity entity = factory.manufacturePojo(ServicioEntity.class);
            entityManager.persist(entity);
            proveedor.getServicios().add(entity);
            nuevaLista.add(entity);
        }
        proveedorServicioService.replaceServicios(proveedor.getId(), nuevaLista);

        List<ServicioEntity> servicioEntities = proveedorServicioService.getServicios(proveedor.getId());
        for (ServicioEntity aNuevaLista : nuevaLista) {
            assertTrue(servicioEntities.contains(aNuevaLista));
        }
    }
    @Test
    void testReplaceServicios2() throws EntityNotFoundException{
        List<ServicioEntity> nuevaLista = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            ServicioEntity entity = factory.manufacturePojo(ServicioEntity.class);
            entityManager.persist(entity);
            nuevaLista.add(entity);
        }
        proveedorServicioService.replaceServicios(proveedor.getId(), nuevaLista);

        List<ServicioEntity> servicioEntities = proveedorServicioService.getServicios(proveedor.getId());
        for (ServicioEntity aNuevaLista : nuevaLista) {
            assertTrue(servicioEntities.contains(aNuevaLista));
        }
    }
    @Test
    void testReplaceInvalidServicios(){
        assertThrows(EntityNotFoundException.class, ()->{
            List<ServicioEntity> nuevaLista = new ArrayList<>();
            ServicioEntity entity = factory.manufacturePojo(ServicioEntity.class);
            entity.setId(0L);
            nuevaLista.add(entity);
            proveedorServicioService.replaceServicios(proveedor.getId(), nuevaLista);
        });
    }

    @Test
    void testReplaceServiciosInvalidProveedor(){
        assertThrows(EntityNotFoundException.class, ()->{
            List<ServicioEntity> nuevaLista = new ArrayList<>();
            for (int i = 0; i < 3; i++) {
                ServicioEntity entity = factory.manufacturePojo(ServicioEntity.class);
                entityManager.persist(entity);
                nuevaLista.add(entity);
            }
            proveedorServicioService.replaceServicios(0L, nuevaLista);
        });
    }

    @Test
    void testReplaceServiciosInvalidServicio(){
        assertThrows(EntityNotFoundException.class, ()->{
            List<ServicioEntity> nuevaLista = new ArrayList<>();
            ServicioEntity entity = factory.manufacturePojo(ServicioEntity.class);
            entity.setId(0L);
            nuevaLista.add(entity);
            proveedorServicioService.replaceServicios(proveedor.getId(), nuevaLista);
        });
    }

    @Test
    void testRemoveServicio() throws EntityNotFoundException, IllegalOperationException{
        ServicioEntity servicioEntity = servicioList.get(0);
        proveedorServicioService.removeServicio(proveedor.getId(), servicioEntity.getId());
        List<ServicioEntity> servicioEntities = proveedorServicioService.getServicios(proveedor.getId());
        assertFalse(servicioEntities.contains(servicioEntity));
    }

    @Test
    void testRemoveInvalidServicio(){
        assertThrows(EntityNotFoundException.class, ()->{
            proveedorServicioService.removeServicio(proveedor.getId(), 0L);
        });
    }

    @Test
    void testRemoveInvalidProveedor(){
        assertThrows(EntityNotFoundException.class, ()->{
            ServicioEntity servicioEntity = servicioList.get(0);
            proveedorServicioService.removeServicio(0L, servicioEntity.getId());
        });
    }



}