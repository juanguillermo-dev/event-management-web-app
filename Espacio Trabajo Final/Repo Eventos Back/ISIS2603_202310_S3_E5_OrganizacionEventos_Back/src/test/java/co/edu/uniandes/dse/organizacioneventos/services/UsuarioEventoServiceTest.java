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
import co.edu.uniandes.dse.organizacioneventos.entities.UsuarioEntity;
import co.edu.uniandes.dse.organizacioneventos.exceptions.EntityNotFoundException;
import co.edu.uniandes.dse.organizacioneventos.exceptions.IllegalOperationException;
import uk.co.jemos.podam.api.PodamFactory;
import uk.co.jemos.podam.api.PodamFactoryImpl;

/**
 * Pruebas de logica de la relacion Editorial - Books
 *
 * @author ISIS2603
 */
@ExtendWith(SpringExtension.class)
@DataJpaTest
@Transactional
@Import({ UsuarioService.class, UsuarioEventoService.class })
public class UsuarioEventoServiceTest {


    @Autowired
	private UsuarioEventoService usuarioEventoService;

	@Autowired
	private TestEntityManager entityManager;

	private PodamFactory factory = new PodamFactoryImpl();

	private List<UsuarioEntity> usuariosList = new ArrayList<>();
	private List<EventoEntity> eventosList = new ArrayList<>();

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
		entityManager.getEntityManager().createQuery("delete from EventoEntity").executeUpdate();
		entityManager.getEntityManager().createQuery("delete from UsuarioEntity").executeUpdate();
	}

	/**
	 * Inserta los datos iniciales para el correcto funcionamiento de las pruebas.
	 */
	private void insertData() {
		for (int i = 0; i < 3; i++) {
			EventoEntity evento = factory.manufacturePojo(EventoEntity.class);
			entityManager.persist(evento);
			eventosList.add(evento);
		}

		for (int i = 0; i < 3; i++) {
			UsuarioEntity entity = factory.manufacturePojo(UsuarioEntity.class);
			entityManager.persist(entity);
			usuariosList.add(entity);
			if (i == 0) {
				eventosList.get(i).setUsuario(entity);
				entity.getEventos().add(eventosList.get(i));
			}
		}
	}

	/**
	 * Prueba para asociar un Book existente a un Editorial.
	 * 
	 * @throws EntityNotFoundException
	 */
	@Test
	void testAddEvento() throws EntityNotFoundException {
		UsuarioEntity entity = usuariosList.get(0);
		EventoEntity eventoEntity = eventosList.get(1);
		EventoEntity response = usuarioEventoService.addEvento(eventoEntity.getId(), entity.getId());

		assertNotNull(response);
		assertEquals(eventoEntity.getId(), response.getId());
	}
	
	/**
	 * Prueba para asociar un Book que no existe a un Editorial.
	 * 
	 * @throws EntityNotFoundException
	 */
	@Test
	void testAddInvalidEvento() {
		assertThrows(EntityNotFoundException.class, ()->{
			UsuarioEntity entity = usuariosList.get(0);
			usuarioEventoService.addEvento(0L, entity.getId());
		});
	}
	
	/**
	 * Prueba para asociar un Book a una Editorial que no existe.
	 * 
	 * @throws EntityNotFoundException
	 */
	@Test
	void testAddEventoInvalidUsuario() {
		assertThrows(EntityNotFoundException.class, ()->{
			EventoEntity eventoEntity = eventosList.get(1);
			usuarioEventoService.addEvento(eventoEntity.getId(), 0L);
		});
	}

	/**
	 * Prueba para obtener una colección de instancias de Books asociadas a una
	 * instancia Editorial.
	 * 
	 * @throws EntityNotFoundException
	 */

	@Test
	void testGetEventos() throws EntityNotFoundException {
		List<EventoEntity> list = usuarioEventoService.getEventos(usuariosList.get(0).getId());
		assertEquals(1, list.size());
	}
	
	/**
	 * Prueba para obtener una colección de instancias de Books asociadas a una
	 * instancia Editorial que no existe.
	 * 
	 * @throws EntityNotFoundException
	 */

	@Test
	void testGetEventosInvalidsuario() {
		assertThrows(EntityNotFoundException.class,()->{
			usuarioEventoService.getEventos(0L);
		});
	}

	/**
	 * Prueba para obtener una instancia de Book asociada a una instancia Editorial.
	 * 
	 * @throws IllegalOperationException
	 * @throws EntityNotFoundException
	 *
	 * @throws co.edu.uniandes.dse.organizacioneventos.exceptions.BusinessLogicException
	 */
	@Test
	void testGetEvento() throws EntityNotFoundException, IllegalOperationException {
		UsuarioEntity entity = usuariosList.get(0);
		EventoEntity eventoEntity = eventosList.get(0);
		EventoEntity response = usuarioEventoService.getEvento(entity.getId(), eventoEntity.getId());

		assertEquals(eventoEntity.getId(), response.getId());
		assertEquals(eventoEntity.getNombre(), response.getNombre());
		assertEquals(eventoEntity.getEstadoDeorganizacion(), response.getEstadoDeorganizacion());
		assertEquals(eventoEntity.getGastoAproximado(), response.getGastoAproximado());
		assertEquals(eventoEntity.getFecha(), response.getFecha());
        assertEquals(eventoEntity.getNumInvitados(), response.getNumInvitados());
        assertEquals(eventoEntity.getImagenURL(), response.getImagenURL());
	}
	
	/**
	 * Prueba para obtener una instancia de Book asociada a una instancia Editorial que no existe.
	 * 
	 * @throws EntityNotFoundException
	 *
	 */
	@Test
	void testGetEventoInvalidUsuario()  {
		assertThrows(EntityNotFoundException.class, ()->{
			EventoEntity eventoEntity = eventosList.get(0);
			usuarioEventoService.getEvento(0L, eventoEntity.getId());
		});
	}
	
	/**
	 * Prueba para obtener una instancia de Book que no existe asociada a una instancia Editorial.
	 * 
	 * @throws EntityNotFoundException
	 * 
	 */
	@Test
	void testGetInvalidEvento()  {
		assertThrows(EntityNotFoundException.class, ()->{
			UsuarioEntity entity = usuariosList.get(0);
			usuarioEventoService.getEvento(entity.getId(), 0L);
		});
	}

	/**
	 * Prueba para obtener una instancia de Books asociada a una instancia Editorial
	 * que no le pertenece.
	 *
	 * @throws co.edu.uniandes.csw.bookstore.exceptions.BusinessLogicException
	 */
	@Test
	public void getEventoNoAsociadoTest() {
		assertThrows(IllegalOperationException.class, () -> {
			UsuarioEntity entity = usuariosList.get(0);
			EventoEntity eventoEntity = eventosList.get(1);
			usuarioEventoService.getEvento(entity.getId(), eventoEntity.getId());
		});
	}

	/**
	 * Prueba para remplazar las instancias de Books asociadas a una instancia de
	 * Editorial.
	 */
	@Test
	void testReplaceEventos() throws EntityNotFoundException {
		UsuarioEntity entity = usuariosList.get(0);
		List<EventoEntity> list = eventosList.subList(1, 3);
		usuarioEventoService.replaceEventos(entity.getId(), list);

		for (EventoEntity evento : list) {
			EventoEntity e = entityManager.find(EventoEntity.class, evento.getId());
			assertTrue(e.getUsuario().equals(entity));
		}
	}
	
	/**
	 * Prueba para remplazar las instancias de Books que no existen asociadas a una instancia de
	 * Editorial.
	 */
	@Test
	void testReplaceInvalidEventos() {
		assertThrows(EntityNotFoundException.class, ()->{
			UsuarioEntity entity = usuariosList.get(0);
			
			List<EventoEntity> eventos = new ArrayList<>();
			EventoEntity newEvento = factory.manufacturePojo(EventoEntity.class);
			newEvento.setId(0L);
			eventos.add(newEvento);
			
			usuarioEventoService.replaceEventos(entity.getId(), eventos);
		});
	}
	
	/**
	 * Prueba para remplazar las instancias de Books asociadas a una instancia de
	 * Editorial que no existe.
	 */
	@Test
	void testReplaceBooksInvalidEditorial() throws EntityNotFoundException {
		assertThrows(EntityNotFoundException.class, ()->{
			List<EventoEntity> list = eventosList.subList(1, 3);
			usuarioEventoService.replaceEventos(0L, list);
		});
	}


    
}
