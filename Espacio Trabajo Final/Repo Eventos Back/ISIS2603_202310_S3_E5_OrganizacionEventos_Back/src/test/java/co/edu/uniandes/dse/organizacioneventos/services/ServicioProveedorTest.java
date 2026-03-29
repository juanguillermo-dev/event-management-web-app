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
@Import({ServicioProveedorService.class, ProveedorService.class})

public class ServicioProveedorTest {
    
    @Autowired
    private ServicioProveedorService servicioproveedorService;

    @Autowired
    private ProveedorService proveedorService;

    @Autowired
    private TestEntityManager entityManager;

    private PodamFactory factory = new PodamFactoryImpl();

	private ServicioEntity servicio = new ServicioEntity();
    private List<ServicioEntity> servicioList = new ArrayList<>();
    private List <ProveedorEntity> proveedorlist = new ArrayList<>();
    
    @BeforeEach
	void setUp() {
		clearData();
		insertData();
	}

    private void clearData() {
		entityManager.getEntityManager().createQuery("delete from ServicioEntity").executeUpdate();
		entityManager.getEntityManager().createQuery("delete from ProveedorEntity").executeUpdate();
	}

	
	private void insertData() {
		

		servicio = factory.manufacturePojo(ServicioEntity.class);
		entityManager.persist(servicio);

		for (int i = 0; i < 3; i++) {
			ProveedorEntity entity = factory.manufacturePojo(ProveedorEntity.class);

            entity.getServicios().add(servicio);

			entityManager.persist(entity);

            proveedorlist.add(entity);

            servicio.getProveedores().add(entity);
			
			
		}
	}

	@Test
	void testAddProveedor() throws EntityNotFoundException, IllegalOperationException {
		ProveedorEntity newProveedor = factory.manufacturePojo(ProveedorEntity.class);
		
		proveedorService.createProveedor(newProveedor);

		ProveedorEntity proveedorEntity = servicioproveedorService.addProveedor(servicio.getId(), newProveedor.getId());
		assertNotNull(proveedorEntity);

		assertEquals(proveedorEntity.getId(), newProveedor.getId());
        assertEquals(proveedorEntity.getNombre(), newProveedor.getNombre());
        assertEquals(proveedorEntity.getDescripcion(), newProveedor.getDescripcion());
        assertEquals(proveedorEntity.getTipoProveedor(), newProveedor.getTipoProveedor());
        assertEquals(proveedorEntity.getImagenUrl(), newProveedor.getImagenUrl());

	

		ProveedorEntity lastproveedor = servicioproveedorService.getproveedor(servicio.getId(), newProveedor.getId());

		assertEquals(lastproveedor.getId(), newProveedor.getId());
        assertEquals(lastproveedor.getNombre(), newProveedor.getNombre());
        assertEquals(lastproveedor.getDescripcion(), newProveedor.getDescripcion());
        assertEquals(lastproveedor.getTipoProveedor(), newProveedor.getTipoProveedor());
        assertEquals(lastproveedor.getImagenUrl(), newProveedor.getImagenUrl());


	}

	@Test
	void testAddProveedorInvalidServicio() {
		assertThrows(EntityNotFoundException.class, () -> {
			ProveedorEntity newProveedor = factory.manufacturePojo(ProveedorEntity.class);
			
			proveedorService.createProveedor(newProveedor);
			servicioproveedorService.addProveedor(0L, newProveedor.getId());
		});
	}

	@Test
	void testAddInvalidProveedor() {
		assertThrows(EntityNotFoundException.class, () -> {
			servicioproveedorService.addProveedor(servicio.getId(), 0L);
		});
	}

	@Test
	void testGetProveedores() throws EntityNotFoundException {
		List<ProveedorEntity> proveedorEntities = servicioproveedorService.getProveedores(servicio.getId());

		assertEquals(proveedorlist.size(), proveedorEntities.size());

		for (int i = 0; i < proveedorlist.size(); i++) {
			assertTrue(proveedorEntities.contains(proveedorlist.get(0)));
		}
	}

	@Test
	void testGetProveedoresInvalidServicio() {
		assertThrows(EntityNotFoundException.class, () -> {
			servicioproveedorService.getProveedores(0L);
		});
	}

	@Test
	void testGetProveedor() throws EntityNotFoundException, IllegalOperationException {
		ProveedorEntity proveedorEntity = proveedorlist.get(0);
		ProveedorEntity proveedor = servicioproveedorService.getproveedor(servicio.getId(), proveedorEntity.getId());
		assertNotNull(proveedor);
		assertEquals(proveedorEntity.getId(), proveedor.getId());
        assertEquals(proveedorEntity.getNombre(), proveedor.getNombre());
        assertEquals(proveedorEntity.getDescripcion(), proveedor.getDescripcion());
        assertEquals(proveedorEntity.getTipoProveedor(), proveedor.getTipoProveedor());
        assertEquals(proveedorEntity.getImagenUrl(), proveedor.getImagenUrl());

	
	}
	@Test
	void testGetProveedorInvalidServicio() {
		assertThrows(EntityNotFoundException.class, () -> {
			ProveedorEntity proveedorEntity = proveedorlist.get(0);
			servicioproveedorService.getproveedor(0L, proveedorEntity.getId());
		});
	}

	@Test
	void testGetInvalidProveedor() {
		assertThrows(EntityNotFoundException.class, () -> {
			servicioproveedorService.getproveedor(servicio.getId(), 0L);
		});
	}

	@Test
	void testGetProveedorNotAssociatedServicio() {
		assertThrows(IllegalOperationException.class, () -> {
			ServicioEntity servicioEntity = factory.manufacturePojo(ServicioEntity.class);
			entityManager.persist(servicioEntity);

			ProveedorEntity proveedorEntity = factory.manufacturePojo(ProveedorEntity.class);
		
			entityManager.persist(proveedorEntity);

			servicioproveedorService.getproveedor(servicioEntity.getId(), proveedorEntity.getId());
		});
	}

	@Test
	void testReplaceProveedores() throws EntityNotFoundException, IllegalOperationException {
		List<ProveedorEntity> nuevaLista = new ArrayList<>();
		
		for (int i = 0; i < 3; i++) {
			ProveedorEntity entity = factory.manufacturePojo(ProveedorEntity.class);
		
			entityManager.persist(entity);
			nuevaLista.add(entity);
		}
		
		servicioproveedorService.addProveedores(servicio.getId(), nuevaLista);
		
		List<ProveedorEntity> proveedorEntities = entityManager.find(ServicioEntity.class, servicio.getId()).getProveedores();
		for (ProveedorEntity item : nuevaLista) {
			assertTrue(proveedorEntities.contains(item));
		}
	}

	@Test
	void testReplaceProveedoresInvalidServicio() {
		assertThrows(EntityNotFoundException.class, () -> {
			List<ProveedorEntity> nuevaLista = new ArrayList<>();
			for (int i = 0; i < 3; i++) {
				ProveedorEntity entity = factory.manufacturePojo(ProveedorEntity.class);
				
				proveedorService.createProveedor(entity);
				nuevaLista.add(entity);
			}
			servicioproveedorService.addProveedores(0L, nuevaLista);
		});
	}

	
	@Test
	void testReplaceInvalidProvedores() {
		assertThrows(EntityNotFoundException.class, () -> {
			List<ProveedorEntity> nuevaLista = new ArrayList<>();
			ProveedorEntity entity = factory.manufacturePojo(ProveedorEntity.class);
			
			entity.setId(0L);
			nuevaLista.add(entity);
			servicioproveedorService.addProveedores(servicio.getId(), nuevaLista);
		});
	}
	@Test
	void testRemoveProveedor() throws EntityNotFoundException {
		for (ProveedorEntity proveedor : proveedorlist) {
			servicioproveedorService.removeProveedor(servicio.getId(), proveedor.getId());
		}
		assertTrue(servicioproveedorService.getProveedores(servicio.getId()).isEmpty());
	}

	/**
	 * Prueba desasociar un libro con un autor que no existe.
	 *
	 */
	@Test
	void testRemoveProveedorInvalidServicio() {
		assertThrows(EntityNotFoundException.class, () -> {
			for (ProveedorEntity proveedor : proveedorlist) {
				servicioproveedorService.removeProveedor(0L, proveedor.getId());
			}
		});
	}

	/**
	 * Prueba desasociar un libro que no existe con un autor.
	 *
	 */
	@Test
	void testRemoveInvalidProveedor() {
		assertThrows(EntityNotFoundException.class, () -> {
			servicioproveedorService.removeProveedor(servicio.getId(), 0L);
		});
	}
}
