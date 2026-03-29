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
import co.edu.uniandes.dse.organizacioneventos.entities.PaqueteEntity;
import co.edu.uniandes.dse.organizacioneventos.entities.UsuarioEntity;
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
@Import({ PaqueteEventoService.class, EventoService.class })
public class PaqueteEventoServiceTest {

    @Autowired
	private PaqueteEventoService paqueteEventoService;

	@Autowired
	private EventoService eventoService;

	@Autowired
	private TestEntityManager entityManager;

	private PodamFactory factory = new PodamFactoryImpl();

	private PaqueteEntity paquete = new PaqueteEntity();
	private UsuarioEntity usuario = new UsuarioEntity();
	private List<EventoEntity> eventoList = new ArrayList<>();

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
		entityManager.getEntityManager().createQuery("delete from EventoEntity").executeUpdate();
	}

	/**
	 * Inserta los datos iniciales para el correcto funcionamiento de las pruebas.
	 */
	private void insertData() {
		usuario = factory.manufacturePojo(UsuarioEntity.class);
		entityManager.persist(usuario);

		paquete = factory.manufacturePojo(PaqueteEntity.class);
		entityManager.persist(paquete);

		for (int i = 0; i < 3; i++) {
			EventoEntity entity = factory.manufacturePojo(EventoEntity.class);
			entity.setUsuario(usuario);
			entity.getPaquetes().add(paquete);
			entityManager.persist(entity);
			eventoList.add(entity);
			paquete.getEventos().add(entity);
		}
	}

	/**
	 * Prueba para asociar un libro a un author.
	 *
	 */
	@Test
	void testAddEvento() throws EntityNotFoundException, IllegalOperationException {
		EventoEntity newEvento = factory.manufacturePojo(EventoEntity.class);
		newEvento.setUsuario(usuario);
		eventoService.createEvento(newEvento);

		EventoEntity eventoEntity = paqueteEventoService.addEvento(paquete.getId(), newEvento.getId());
		assertNotNull(eventoEntity);

        assertEquals(eventoEntity.getId(), newEvento.getId());
		assertEquals(eventoEntity.getNombre(), newEvento.getNombre());
		assertEquals(eventoEntity.getEstadoDeorganizacion(), newEvento.getEstadoDeorganizacion());
		assertEquals(eventoEntity.getGastoAproximado(), newEvento.getGastoAproximado());
		assertEquals(eventoEntity.getFecha(), newEvento.getFecha());
        assertEquals(eventoEntity.getNumInvitados(), newEvento.getNumInvitados());
        assertEquals(eventoEntity.getImagenURL(), newEvento.getImagenURL());

		EventoEntity lastEvento = paqueteEventoService.getEvento(paquete.getId(), newEvento.getId());

        assertEquals(lastEvento.getId(), newEvento.getId());
		assertEquals(lastEvento.getNombre(), newEvento.getNombre());
		assertEquals(lastEvento.getEstadoDeorganizacion(), newEvento.getEstadoDeorganizacion());
		assertEquals(lastEvento.getGastoAproximado(), newEvento.getGastoAproximado());
		assertEquals(lastEvento.getFecha(), newEvento.getFecha());
        assertEquals(lastEvento.getNumInvitados(), newEvento.getNumInvitados());
        assertEquals(lastEvento.getImagenURL(), newEvento.getImagenURL());



	}
	

	/**
	 * Prueba para asociar un libro a un author que no existe.
	 *
	 */

	@Test
	void testAddEventoInvalidPaquete() {
		assertThrows(EntityNotFoundException.class, () -> {
			EventoEntity newEvento = factory.manufacturePojo(EventoEntity.class);
			newEvento.setUsuario(usuario);
			eventoService.createEvento(newEvento);
			paqueteEventoService.addEvento(0L, newEvento.getId());
		});
	}

	/**
	 * Prueba para asociar un libro que no existe a un author.
	 *
	 */
	@Test
	void testAddInvalidEvento() {
		assertThrows(EntityNotFoundException.class, () -> {
			paqueteEventoService.addEvento(paquete.getId(), 0L);
		});
	}

	/**
	 * Prueba para consultar la lista de libros de un autor.
	 */
	@Test
	void testGetEventos() throws EntityNotFoundException {
		List<EventoEntity> eventoEntities = paqueteEventoService.getEventos(paquete.getId());

		assertEquals(eventoList.size(), eventoEntities.size());

		for (int i = 0; i < eventoList.size(); i++) {
			assertTrue(eventoEntities.contains(eventoList.get(0)));
		}
	}

	/**
	 * Prueba para consultar la lista de libros de un autor que no existe.
	 */
	@Test
	void testGetEventosInvalidPaquete() {
		assertThrows(EntityNotFoundException.class, () -> {
			paqueteEventoService.getEventos(0L);
		});
	}

	/**
	 * Prueba para consultar un libro de un autor.
	 *
	 * @throws throws EntityNotFoundException, IllegalOperationException
	 */
	@Test
	void testGetEvento() throws EntityNotFoundException, IllegalOperationException {
		EventoEntity eventoEntity = eventoList.get(0);
		EventoEntity evento = paqueteEventoService.getEvento(paquete.getId(), eventoEntity.getId());
		assertNotNull(evento);

        assertEquals(eventoEntity.getId(), evento.getId());
		assertEquals(eventoEntity.getNombre(), evento.getNombre());
		assertEquals(eventoEntity.getEstadoDeorganizacion(), evento.getEstadoDeorganizacion());
		assertEquals(eventoEntity.getGastoAproximado(), evento.getGastoAproximado());
		assertEquals(eventoEntity.getFecha(), evento.getFecha());
        assertEquals(eventoEntity.getNumInvitados(), evento.getNumInvitados());
        assertEquals(eventoEntity.getImagenURL(), evento.getImagenURL());
	}

	/**
	 * Prueba para consultar un libro de un autor que no existe.
	 *
	 * @throws throws EntityNotFoundException, IllegalOperationException
	 */
	@Test
	void testGetEventoInvalidPaquete() {
		assertThrows(EntityNotFoundException.class, () -> {
			EventoEntity eventoEntity = eventoList.get(0);
			paqueteEventoService.getEvento(0L, eventoEntity.getId());
		});
	}

	/**
	 * Prueba para consultar un libro que no existe de un autor.
	 *
	 * @throws throws EntityNotFoundException, IllegalOperationException
	 */
	@Test
	void testGetInvalidEvento() {
		assertThrows(EntityNotFoundException.class, () -> {
			paqueteEventoService.getEvento(paquete.getId(), 0L);
		});
	}

	/**
	 * Prueba para consultar un libro que no está asociado a un autor.
	 *
	 * @throws throws EntityNotFoundException, IllegalOperationException
	 */
	@Test
	void testGetEventoNotAssociatedPaquete() {
		assertThrows(IllegalOperationException.class, () -> {
			PaqueteEntity paqueteEntity = factory.manufacturePojo(PaqueteEntity.class);
			entityManager.persist(paqueteEntity);

			EventoEntity eventoEntity = factory.manufacturePojo(EventoEntity.class);
			eventoEntity.setUsuario(usuario);
			entityManager.persist(eventoEntity);

			paqueteEventoService.getEvento(paqueteEntity.getId(), eventoEntity.getId());
		});
	}

	/**
	 * Prueba para actualizar los libros de un autor.
	 *
	 * @throws EntityNotFoundException, IllegalOperationException
	 */
	@Test
	void testReplaceEventos() throws EntityNotFoundException, IllegalOperationException {
		List<EventoEntity> nuevaLista = new ArrayList<>();
		
		for (int i = 0; i < 3; i++) {
			EventoEntity entity = factory.manufacturePojo(EventoEntity.class);
			entity.setUsuario(usuario);
			entityManager.persist(entity);
			nuevaLista.add(entity);
		}
		
		paqueteEventoService.addEventos(paquete.getId(), nuevaLista);
		
		List<EventoEntity> eventoEntities = entityManager.find(PaqueteEntity.class, paquete.getId()).getEventos();
		for (EventoEntity item : nuevaLista) {
			assertTrue(eventoEntities.contains(item));
		}
	}
	
	/**
	 * Prueba para actualizar los libros de un autor que no existe.
	 *
	 * @throws EntityNotFoundException, IllegalOperationException
	 */
	@Test
	void testReplaceEventosInvalidPaquete() {
		assertThrows(EntityNotFoundException.class, () -> {
			List<EventoEntity> nuevaLista = new ArrayList<>();
			for (int i = 0; i < 3; i++) {
				EventoEntity entity = factory.manufacturePojo(EventoEntity.class);
				entity.setUsuario(usuario);
				eventoService.createEvento(entity);
				nuevaLista.add(entity);
			}
			paqueteEventoService.addEventos(0L, nuevaLista);
		});
	}

	/**
	 * Prueba para actualizar los libros que no existen de un autor.
	 *
	 * @throws EntityNotFoundException, IllegalOperationException
	 */
	@Test
	void testReplaceInvalidEventos() {
		assertThrows(EntityNotFoundException.class, () -> {
			List<EventoEntity> nuevaLista = new ArrayList<>();
			EventoEntity entity = factory.manufacturePojo(EventoEntity.class);
			entity.setUsuario(usuario);
			entity.setId(0L);
			nuevaLista.add(entity);
			paqueteEventoService.addEventos(paquete.getId(), nuevaLista);
		});
	}

	/**
	 * Prueba desasociar un libro con un autor.
	 *
	 */
	@Test
	void testRemoveEvento() throws EntityNotFoundException {
		for (EventoEntity evento : eventoList) {
			paqueteEventoService.removeEvento(paquete.getId(), evento.getId());
		}
		assertTrue(paqueteEventoService.getEventos(paquete.getId()).isEmpty());
	}

	/**
	 * Prueba desasociar un libro con un autor que no existe.
	 *
	 */
	@Test
	void testRemoveEventoInvalidPaquete() {
		assertThrows(EntityNotFoundException.class, () -> {
			for (EventoEntity evento : eventoList) {
				paqueteEventoService.removeEvento(0L, evento.getId());
			}
		});
	}

	/**
	 * Prueba desasociar un libro que no existe con un autor.
	 *
	 */
	@Test
	void testRemoveInvalidEvento() {
		assertThrows(EntityNotFoundException.class, () -> {
			paqueteEventoService.removeEvento(paquete.getId(), 0L);
		});
	}
    
}
