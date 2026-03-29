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
import co.edu.uniandes.dse.organizacioneventos.entities.PaqueteEntity;
import co.edu.uniandes.dse.organizacioneventos.entities.ProveedorEntity;
import co.edu.uniandes.dse.organizacioneventos.exceptions.EntityNotFoundException;
import co.edu.uniandes.dse.organizacioneventos.exceptions.IllegalOperationException;
import uk.co.jemos.podam.api.PodamFactory;
import uk.co.jemos.podam.api.PodamFactoryImpl;

/**
 * Pruebas de logica de la relacion Author - Books
 *
 * @author ISIS2603
 */
@ExtendWith(SpringExtension.class)
@DataJpaTest
@Transactional
@Import({ PaqueteServicioService.class, ServicioService.class })
public class PaqueteServicioServiceTest {

    @Autowired
	private PaqueteServicioService paqueteServicioService;

	@Autowired
	private ServicioService servicioService;

	@Autowired
	private TestEntityManager entityManager;

	private PodamFactory factory = new PodamFactoryImpl();

	private PaqueteEntity paquete = new PaqueteEntity();
	private ProveedorEntity proveedor = new ProveedorEntity();
	private List<ServicioEntity> servicioList = new ArrayList<>();
	private List <ProveedorEntity> proveedorlist = new ArrayList<>();
	private ServicioEntity servicio = new ServicioEntity();

	/**
	 * Configuración inicial de la prueba.
	 */
	@BeforeEach
	void setUp() {
		clearData();
		insertData();
	}

	/**
	 * Limpia las tablas que están implicadas en la prueba.
	 */
	private void clearData() {
		entityManager.getEntityManager().createQuery("delete from PaqueteEntity").executeUpdate();
		entityManager.getEntityManager().createQuery("delete from ServicioEntity").executeUpdate();
	}

	/**
	 * Inserta los datos iniciales para el correcto funcionamiento de las pruebas.
	 */
	private void insertData() {
		proveedor = factory.manufacturePojo(ProveedorEntity.class);
		entityManager.persist(proveedor);
		servicio = factory.manufacturePojo(ServicioEntity.class);
		paquete = factory.manufacturePojo(PaqueteEntity.class);
		entityManager.persist(paquete);
		for (int i = 0; i < 3; i++) {
			ProveedorEntity entity = factory.manufacturePojo(ProveedorEntity.class);

            entity.getServicios().add(servicio);

			entityManager.persist(entity);

            proveedorlist.add(entity);

            servicio.getProveedores().add(entity);


		}

		for (int i = 0; i < 3; i++) {
			ServicioEntity entity = factory.manufacturePojo(ServicioEntity.class);
			entity.getProveedores().add(proveedor);
			entity.getPaquetes().add(paquete);
			entityManager.persist(entity);
			servicioList.add(entity);
			paquete.getServicios().add(entity);
		}
	}

	/**
	 * Prueba para asociar un libro a un author.
	 *
	 */
	@Test
	void testAddServicio() throws EntityNotFoundException, IllegalOperationException {
		ServicioEntity newServicio = factory.manufacturePojo(ServicioEntity.class);
		newServicio.setProveedores(proveedorlist);
		servicioService.createServicio(newServicio);

		ServicioEntity servicioEntity = paqueteServicioService.addServicio(paquete.getId(), newServicio.getId());
		assertNotNull(servicioEntity);

        assertEquals(servicioEntity.getId(), newServicio.getId());
		assertEquals(servicioEntity.getNombre(), newServicio.getNombre());
		assertEquals(servicioEntity.getTipoServicio(), newServicio.getTipoServicio());
		assertEquals(servicioEntity.getPrecio(), newServicio.getPrecio());
		assertEquals(servicioEntity.getDescripcion(), newServicio.getDescripcion());
        assertEquals(servicioEntity.getImagenURL(), newServicio.getImagenURL());

		ServicioEntity lastServicio = paqueteServicioService.getServicio(paquete.getId(), newServicio.getId());

        assertEquals(lastServicio.getId(), newServicio.getId());
        assertEquals(lastServicio.getNombre(), newServicio.getNombre());
		assertEquals(lastServicio.getTipoServicio(), newServicio.getTipoServicio());
		assertEquals(lastServicio.getPrecio(), newServicio.getPrecio());
		assertEquals(lastServicio.getDescripcion(), newServicio.getDescripcion());
        assertEquals(lastServicio.getImagenURL(), newServicio.getImagenURL());

     


	}
	

	/**
	 * Prueba para asociar un libro a un author que no existe.
	 *
	 */

	@Test
	void testAddServicioInvalidPaquete() {
		assertThrows(EntityNotFoundException.class, () -> {
			ServicioEntity newServicio = factory.manufacturePojo(ServicioEntity.class);
			newServicio.setProveedores(proveedorlist);
			servicioService.createServicio(newServicio);
			paqueteServicioService.addServicio(0L, newServicio.getId());
		});
	}

	/**
	 * Prueba para asociar un libro que no existe a un author.
	 *
	 */
	@Test
	void testAddInvalidServicio() {
		assertThrows(EntityNotFoundException.class, () -> {
			paqueteServicioService.addServicio(paquete.getId(), 0L);
		});
	}

	/**
	 * Prueba para consultar la lista de libros de un autor.
	 */
	@Test
	void testGetServicios() throws EntityNotFoundException {
		List<ServicioEntity> servicioEntities = paqueteServicioService.getServicios(paquete.getId());

		assertEquals(servicioList.size(), servicioEntities.size());

		for (int i = 0; i < servicioList.size(); i++) {
			assertTrue(servicioEntities.contains(servicioList.get(0)));
		}
	}

	/**
	 * Prueba para consultar la lista de libros de un autor que no existe.
	 */
	@Test
	void testGetServiciosInvalidPaquete() {
		assertThrows(EntityNotFoundException.class, () -> {
			paqueteServicioService.getServicios(0L);
		});
	}

	/**
	 * Prueba para consultar un libro de un autor.
	 *
	 * @throws throws EntityNotFoundException, IllegalOperationException
	 */
	@Test
	void testGetServicio() throws EntityNotFoundException, IllegalOperationException {
		ServicioEntity servicioEntity = servicioList.get(0);
		ServicioEntity servicio = paqueteServicioService.getServicio(paquete.getId(), servicioEntity.getId());
		assertNotNull(servicio);

        assertEquals(servicioEntity.getId(), servicio.getId());
        assertEquals(servicioEntity.getNombre(), servicio.getNombre());
		assertEquals(servicioEntity.getTipoServicio(), servicio.getTipoServicio());
		assertEquals(servicioEntity.getPrecio(), servicio.getPrecio());
		assertEquals(servicioEntity.getDescripcion(), servicio.getDescripcion());
        assertEquals(servicioEntity.getImagenURL(), servicio.getImagenURL());
    }

	/**
	 * Prueba para consultar un libro de un autor que no existe.
	 *
	 * @throws throws EntityNotFoundException, IllegalOperationException
	 */
	@Test
	void testGetServicioInvalidPaquete() {
		assertThrows(EntityNotFoundException.class, () -> {
			ServicioEntity servicioEntity = servicioList.get(0);
			paqueteServicioService.getServicio(0L, servicioEntity.getId());
		});
	}

	/**
	 * Prueba para consultar un libro que no existe de un autor.
	 *
	 * @throws throws EntityNotFoundException, IllegalOperationException
	 */
	@Test
	void testGetInvalidServicio() {
		assertThrows(EntityNotFoundException.class, () -> {
			paqueteServicioService.getServicio(paquete.getId(), 0L);
		});
	}

	/**
	 * Prueba para consultar un libro que no está asociado a un autor.
	 *
	 * @throws throws EntityNotFoundException, IllegalOperationException
	 */
	@Test
	void testGetServicioNotAssociatedPaquete() {
		assertThrows(IllegalOperationException.class, () -> {
			PaqueteEntity paqueteEntity = factory.manufacturePojo(PaqueteEntity.class);
			entityManager.persist(paqueteEntity);

			ServicioEntity servicioEntity = factory.manufacturePojo(ServicioEntity.class);
			servicioEntity.setProveedores(proveedorlist);
			entityManager.persist(servicioEntity);

			paqueteServicioService.getServicio(paqueteEntity.getId(), servicioEntity.getId());
		});
	}

	/**
	 * Prueba para actualizar los libros de un autor.
	 *
	 * @throws EntityNotFoundException, IllegalOperationException
	 */
	@Test
	void testReplaceServicios() throws EntityNotFoundException, IllegalOperationException {
		List<ServicioEntity> nuevaLista = new ArrayList<>();
		
		for (int i = 0; i < 3; i++) {
			ServicioEntity entity = factory.manufacturePojo(ServicioEntity.class);
			entity.setProveedores(proveedorlist);
			entityManager.persist(entity);
			nuevaLista.add(entity);
		}
		
		paqueteServicioService.addServicios(paquete.getId(), nuevaLista);
		
		List<ServicioEntity> servicioEntities = entityManager.find(PaqueteEntity.class, paquete.getId()).getServicios();
		for (ServicioEntity item : nuevaLista) {
			assertTrue(servicioEntities.contains(item));
		}
	}
	
	/**
	 * Prueba para actualizar los libros de un autor que no existe.
	 *
	 * @throws EntityNotFoundException, IllegalOperationException
	 */
	@Test
	void testReplaceServiciosInvalidPaquete() {
		assertThrows(EntityNotFoundException.class, () -> {
			List<ServicioEntity> nuevaLista = new ArrayList<>();
			for (int i = 0; i < 3; i++) {
				ServicioEntity entity = factory.manufacturePojo(ServicioEntity.class);
				entity.setProveedores(proveedorlist);
				servicioService.createServicio(entity);
				nuevaLista.add(entity);
			}
			paqueteServicioService.addServicios(0L, nuevaLista);
		});
	}

	/**
	 * Prueba para actualizar los libros que no existen de un autor.
	 *
	 * @throws EntityNotFoundException, IllegalOperationException
	 */
	@Test
	void testReplaceInvalidServicios() {
		assertThrows(EntityNotFoundException.class, () -> {
			List<ServicioEntity> nuevaLista = new ArrayList<>();
			ServicioEntity entity = factory.manufacturePojo(ServicioEntity.class);
			entity.setProveedores(proveedorlist);
			entity.setId(0L);
			nuevaLista.add(entity);
			paqueteServicioService.addServicios(paquete.getId(), nuevaLista);
		});
	}

	/**
	 * Prueba desasociar un libro con un autor.
	 *
	 */
	@Test
	void testRemoveServicio() throws EntityNotFoundException {
		for (ServicioEntity evento : servicioList) {
			paqueteServicioService.removeServicio(paquete.getId(), evento.getId());
		}
		assertTrue(paqueteServicioService.getServicios(paquete.getId()).isEmpty());
	}

	/**
	 * Prueba desasociar un libro con un autor que no existe.
	 *
	 */
	@Test
	void testRemoveServicioInvalidPaquete() {
		assertThrows(EntityNotFoundException.class, () -> {
			for (ServicioEntity servicio : servicioList) {
				paqueteServicioService.removeServicio(0L, servicio.getId());
			}
		});
	}

	/**
	 * Prueba desasociar un libro que no existe con un autor.
	 *
	 */
	@Test
	void testRemoveInvalidServicio() {
		assertThrows(EntityNotFoundException.class, () -> {
			paqueteServicioService.removeServicio(paquete.getId(), 0L);
		});
	}
    
}

