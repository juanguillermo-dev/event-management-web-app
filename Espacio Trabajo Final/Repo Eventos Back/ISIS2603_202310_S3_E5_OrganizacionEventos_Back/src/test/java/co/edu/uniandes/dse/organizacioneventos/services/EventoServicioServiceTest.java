package co.edu.uniandes.dse.organizacioneventos.services;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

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
import co.edu.uniandes.dse.organizacioneventos.entities.ServicioEntity;
import co.edu.uniandes.dse.organizacioneventos.entities.UsuarioEntity;
import co.edu.uniandes.dse.organizacioneventos.exceptions.EntityNotFoundException;
import co.edu.uniandes.dse.organizacioneventos.exceptions.IllegalOperationException;
import uk.co.jemos.podam.api.PodamFactory;
import uk.co.jemos.podam.api.PodamFactoryImpl;
/**
 * Pruebas de logica de la relacion Evento - Servicio
 *
 * @author JVR
 */
@ExtendWith(SpringExtension.class)
@DataJpaTest
@Transactional
@Import({ EventoService.class, EventoServicioService.class })

public class EventoServicioServiceTest {
	
	@Autowired
	private EventoServicioService eventoServicioService;
	
	@Autowired
	private TestEntityManager entityManager;

	private PodamFactory factory = new PodamFactoryImpl();

	private EventoEntity evento = new EventoEntity();
	private UsuarioEntity usuario = new UsuarioEntity();
	private List<ServicioEntity> servicioList = new ArrayList<>();

	
    @BeforeEach
	void setUp() {
		clearData();
		insertData();
	}
	
	/**
	 * Limpia las tablas que están implicadas en la prueba.
	 */
	private void clearData() {
		entityManager.getEntityManager().createQuery("delete from ServicioEntity").executeUpdate();
		entityManager.getEntityManager().createQuery("delete from EventoEntity").executeUpdate();
        entityManager.getEntityManager().createQuery("delete from UsuarioEntity").executeUpdate();
	}

	/**
	 * Inserta los datos iniciales para el correcto funcionamiento de las pruebas.
	 */
	private void insertData() {
		usuario = factory.manufacturePojo(UsuarioEntity.class);
		entityManager.persist(usuario);

		evento = factory.manufacturePojo(EventoEntity.class);
		evento.setUsuario(usuario);
		entityManager.persist(evento);

		for (int i = 0; i < 3; i++) {
			ServicioEntity entity = factory.manufacturePojo(ServicioEntity.class);
			entityManager.persist(entity);
			entity.getEventos().add(evento);
			servicioList.add(entity);
			evento.getServicios().add(entity);	
		}
	}

	/**
	 * Prueba para asociar un Servicio a un evento.
	 *
	 */
	@Test
	void testAddservicio() throws EntityNotFoundException, IllegalOperationException {
		EventoEntity newEvento = factory.manufacturePojo(EventoEntity.class);
		newEvento.setUsuario(usuario);
		entityManager.persist(newEvento);
		
		ServicioEntity servicio = factory.manufacturePojo(ServicioEntity.class);
		entityManager.persist(servicio);
		
		eventoServicioService.addServicio(newEvento.getId(), servicio.getId());
		
		ServicioEntity lastServicio = eventoServicioService.getServicio(newEvento.getId(), servicio.getId());
		assertEquals(servicio.getId(), lastServicio.getId());
		assertEquals(servicio.getDescripcion(), lastServicio.getDescripcion());
		assertEquals(servicio.getImagenURL(), lastServicio.getImagenURL());
		assertEquals(servicio.getNombre(), lastServicio.getNombre());
		assertEquals(servicio.getTipoServicio(), lastServicio.getTipoServicio());
        assertEquals(servicio.getPrecio(), lastServicio.getPrecio());
	}
	
	/**
	 * Prueba para asociar un servicio que no existe a un evento.
	 *
	 */
	@Test
	void testAddInvalidServicio() {

		assertThrows(EntityNotFoundException.class, ()->{
			EventoEntity newEvento = factory.manufacturePojo(EventoEntity.class);
			newEvento.setUsuario(usuario);
			entityManager.persist(newEvento);
			eventoServicioService.addServicio(newEvento.getId(), 0L);

		});
	}
	
	/**
	 * Prueba para asociar un servicio a un evento que no existe.
	 *
	 */
	@Test
	void testAddServicioInvalidEvento() throws EntityNotFoundException, IllegalOperationException {
		assertThrows(EntityNotFoundException.class, ()->{
			ServicioEntity servicio = factory.manufacturePojo(ServicioEntity.class);
			entityManager.persist(servicio);
			eventoServicioService.addServicio(0L, servicio.getId());
		});
	}

	/**
	 * Prueba para consultar la lista de servicios de un evento.
	 */
	@Test
	void testGetServicios() throws EntityNotFoundException {
		List<ServicioEntity> authorEntities = eventoServicioService.getServicios(evento.getId());

		assertEquals(servicioList.size(), authorEntities.size());

		for (int i = 0; i < servicioList.size(); i++) {
			assertTrue(authorEntities.contains(servicioList.get(0)));
		}
	}
	
	/**
	 * Prueba para consultar la lista de Servcios de un evento que no existe.
	 */
	@Test
	void testGetServiciosInvalidEvento(){
		assertThrows(EntityNotFoundException.class, ()->{
			eventoServicioService.getServicios(0L);
		});
	}

	/**
	 * Prueba para consultar un servicio de un evento.
	 *
	 * @throws throws EntityNotFoundException, IllegalOperationException
	 */
	@Test
	void testGetServicio() throws EntityNotFoundException, IllegalOperationException {
		ServicioEntity servicioEntity = servicioList.get(0);
		ServicioEntity servicio = eventoServicioService.getServicio(evento.getId(), servicioEntity.getId());
		assertNotNull(servicio);

		assertEquals(servicioEntity.getId(), servicio.getId());
		assertEquals(servicioEntity.getDescripcion(), servicio.getDescripcion());
		assertEquals(servicioEntity.getImagenURL(), servicio.getImagenURL());
		assertEquals(servicioEntity.getNombre(), servicio.getNombre());
		assertEquals(servicioEntity.getTipoServicio(), servicio.getTipoServicio());
        assertEquals(servicioEntity.getPrecio(), servicio.getPrecio());
	}
	
	/**
	 * Prueba para consultar un servicio que no existe de un evento.
	 *
	 * @throws throws EntityNotFoundException, IllegalOperationException
	 */
	@Test
	void testGetInvalidServicio()  {
		assertThrows(EntityNotFoundException.class, ()->{
			eventoServicioService.getServicio(evento.getId(), 0L);
		});
	}
	
	/**
	 * Prueba para consultar un servicio de un evento que no existe.
	 *
	 * @throws throws EntityNotFoundException, IllegalOperationException
	 */
	@Test
	void testGetServicioInvalidEvento() {
		assertThrows(EntityNotFoundException.class, ()->{
			ServicioEntity authorEntity = servicioList.get(0);
			eventoServicioService.getServicio(0L, authorEntity.getId());
		});
	}
	
	/**
	 * Prueba para obtener un servicio no asociado a un evento.
	 *
	 */
	@Test
	void testGetNotAssociatedServicio() {
		assertThrows(IllegalOperationException.class, ()->{
			EventoEntity newEvento = factory.manufacturePojo(EventoEntity.class);
			newEvento.setUsuario(usuario);
			entityManager.persist(newEvento);
			ServicioEntity servicio = factory.manufacturePojo(ServicioEntity.class);
			entityManager.persist(servicio);
			eventoServicioService.getServicio(newEvento.getId(), servicio.getId());
		});
	}

	/**
	 * Prueba para actualizar los servicios de un evento.
	 *
	 * @throws EntityNotFoundException
	 */
	@Test
	void testReplaceServicios() throws EntityNotFoundException {
		List<ServicioEntity> nuevaLista = new ArrayList<>();
		for (int i = 0; i < 3; i++) {
			ServicioEntity servicio = factory.manufacturePojo(ServicioEntity.class);
			entityManager.persist(servicio);
			evento.getServicios().add(servicio);
			nuevaLista.add(servicio);
		}
		eventoServicioService.replaceServicios(evento.getId(), nuevaLista);
		
		List<ServicioEntity> servicioEntities = eventoServicioService.getServicios(evento.getId());
		for (ServicioEntity aNuevaLista : nuevaLista) {
			assertTrue(servicioEntities.contains(aNuevaLista));
		}
	}
	
	/**
	 * Prueba para actualizar los servicios de un evento.
	 *
	 * @throws EntityNotFoundException
	 */
	@Test
	void testReplaceServicios2() throws EntityNotFoundException {
		List<ServicioEntity> nuevaLista = new ArrayList<>();
		for (int i = 0; i < 3; i++) {
			ServicioEntity entity = factory.manufacturePojo(ServicioEntity.class);
			entityManager.persist(entity);
			nuevaLista.add(entity);
		}
		eventoServicioService.replaceServicios(evento.getId(), nuevaLista);
		
		List<ServicioEntity> authorEntities = eventoServicioService.getServicios(evento.getId());
		for (ServicioEntity aNuevaLista : nuevaLista) {
			assertTrue(authorEntities.contains(aNuevaLista));
		}
	}
	
	
	/**
	 * Prueba para actualizar los servicios de un evento que no existe.
	 *
	 * @throws EntityNotFoundException
	 */
	@Test
	void testReplaceServiciossInvalidEvento(){
		assertThrows(EntityNotFoundException.class, ()->{
			List<ServicioEntity> nuevaLista = new ArrayList<>();
			for (int i = 0; i < 3; i++) {
				ServicioEntity entity = factory.manufacturePojo(ServicioEntity.class);
				entity.getEventos().add(evento);		
				entityManager.persist(entity);
				nuevaLista.add(entity);
			}
			eventoServicioService.replaceServicios(0L, nuevaLista);
		});
	}
	
	/**
	 * Prueba para actualizar los servicios que no existen de un evento.
	 *
	 * @throws EntityNotFoundException
	 */
	@Test
	void testReplaceInvalidServicios() {
		assertThrows(EntityNotFoundException.class, ()->{
			List<ServicioEntity> nuevaLista = new ArrayList<>();
			ServicioEntity entity = factory.manufacturePojo(ServicioEntity.class);
			entity.setId(0L);
			nuevaLista.add(entity);
			eventoServicioService.replaceServicios(evento.getId(), nuevaLista);
		});
	}
	
	/**
	 * Prueba para actualizar un servicios de un evento que no existe.
	 *
	 * @throws EntityNotFoundException
	 */
	@Test
	void testReplaceServiciosInvalidEvento(){
		assertThrows(EntityNotFoundException.class, ()->{
			List<ServicioEntity> nuevaLista = new ArrayList<>();
			for (int i = 0; i < 3; i++) {
				ServicioEntity entity = factory.manufacturePojo(ServicioEntity.class);
				entity.getEventos().add(evento);		
				entityManager.persist(entity);
				nuevaLista.add(entity);
			}
			eventoServicioService.replaceServicios(0L, nuevaLista);
		});
	}

	/**
	 * Prueba desasociar un servicio con un evento.
	 *
	 */
	@Test
	void testRemoveServicio() throws EntityNotFoundException {
		for (ServicioEntity servicio : servicioList) {
			eventoServicioService.removeServicio(evento.getId(), servicio.getId());
		}
		assertTrue(eventoServicioService.getServicios(evento.getId()).isEmpty());
	}
	
	/**
	 * Prueba desasociar un autor que no existe con un libro.
	 *
	 */
	@Test
	void testRemoveInvalidServicio(){
		assertThrows(EntityNotFoundException.class, ()->{
			eventoServicioService.removeServicio(evento.getId(), 0L);
		});
	}
	
	/**
	 * Prueba desasociar un autor con un libro que no existe.
	 *
	 */
	@Test
	void testRemoveServicioInvalidEvento(){
		assertThrows(EntityNotFoundException.class, ()->{
			eventoServicioService.removeServicio(0L, servicioList.get(0).getId());
		});
	}

}

