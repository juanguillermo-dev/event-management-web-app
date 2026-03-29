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
import co.edu.uniandes.dse.organizacioneventos.entities.PaqueteEntity;
import co.edu.uniandes.dse.organizacioneventos.entities.UsuarioEntity;
import co.edu.uniandes.dse.organizacioneventos.exceptions.EntityNotFoundException;
import co.edu.uniandes.dse.organizacioneventos.exceptions.IllegalOperationException;
import uk.co.jemos.podam.api.PodamFactory;
import uk.co.jemos.podam.api.PodamFactoryImpl;
/**
 * Pruebas de logica de la relacion Evento - Paquete
 *
 * @author JVR
 */
@ExtendWith(SpringExtension.class)
@DataJpaTest
@Transactional
@Import({EventoPaqueteService.class})

public class EventoPaqueteServiceTest {
    
    @Autowired
	private EventoPaqueteService eventoPaqueteService;
	
	@Autowired
	private TestEntityManager entityManager;

	private PodamFactory factory = new PodamFactoryImpl();

	private EventoEntity evento = new EventoEntity();
	private UsuarioEntity usuario = new UsuarioEntity();
	private List<PaqueteEntity> paqueteList = new ArrayList<>();

	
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
			PaqueteEntity entity = factory.manufacturePojo(PaqueteEntity.class);
			entityManager.persist(entity);
			entity.getEventos().add(evento);
			paqueteList.add(entity);
			evento.getPaquetes().add(entity);	
		}
	}

	/**
	 * Prueba para asociar un paquete a un evento.
	 *
	 */
	@Test
	void testAddpaquete() throws EntityNotFoundException, IllegalOperationException {
		EventoEntity newEvento = factory.manufacturePojo(EventoEntity.class);
		newEvento.setUsuario(usuario);
		entityManager.persist(newEvento);
		
		PaqueteEntity paquete = factory.manufacturePojo(PaqueteEntity.class);
		entityManager.persist(paquete);
		
		eventoPaqueteService.addPaquete(newEvento.getId(), paquete.getId());
		
		PaqueteEntity lastPaquete = eventoPaqueteService.getPaquete(newEvento.getId(), paquete.getId());
		assertEquals(paquete.getId(), lastPaquete.getId());
		assertEquals(paquete.getPrecio(), lastPaquete.getPrecio());
		assertEquals(paquete.getImagenURL(), lastPaquete.getImagenURL());
		assertEquals(paquete.getNombre(), lastPaquete.getNombre());
	}
	
	/**
	 * Prueba para asociar un paquete que no existe a un evento.
	 *
	 */
	@Test
	void testAddInvalidPaquete() {

		assertThrows(EntityNotFoundException.class, ()->{
			EventoEntity newEvento = factory.manufacturePojo(EventoEntity.class);
			newEvento.setUsuario(usuario);
			entityManager.persist(newEvento);
			eventoPaqueteService.addPaquete(newEvento.getId(), 0L);

		});
	}
	
	/**
	 * Prueba para asociar un paquete a un evento que no existe.
	 *
	 */
	@Test
	void testAddInvalidEvento() throws EntityNotFoundException, IllegalOperationException {
		assertThrows(EntityNotFoundException.class, ()->{
			PaqueteEntity paquete = factory.manufacturePojo(PaqueteEntity.class);
			entityManager.persist(paquete);
			eventoPaqueteService.addPaquete(0L, paquete.getId());
		});
	}

	/**
	 * Prueba para consultar la lista de paquetes de un evento.
	 */
	@Test
	void testGetPaquetes() throws EntityNotFoundException {
		List<PaqueteEntity> paqueteEntities = eventoPaqueteService.getPaquetes(evento.getId());

		assertEquals(paqueteList.size(), paqueteEntities.size());

		for (int i = 0; i < paqueteList.size(); i++) {
			assertTrue(paqueteEntities.contains(paqueteList.get(0)));
		}
	}
	
	/**
	 * Prueba para consultar la lista de paquetes de un evento que no existe.
	 */
	@Test
	void testGetPaquetesInvalidEvento(){
		assertThrows(EntityNotFoundException.class, ()->{
			eventoPaqueteService.getPaquetes(0L);
		});
	}

	/**
	 * Prueba para consultar un paquete de un evento.
	 *
	 * @throws throws EntityNotFoundException, IllegalOperationException
	 */
	@Test
	void testGetPaquete() throws EntityNotFoundException, IllegalOperationException {
		PaqueteEntity paqueteEntity = paqueteList.get(0);
		PaqueteEntity paquete = eventoPaqueteService.getPaquete(evento.getId(), paqueteEntity.getId());
		assertNotNull(paquete);

		assertEquals(paqueteEntity.getId(), paquete.getId());
		assertEquals(paqueteEntity.getPrecio(), paquete.getPrecio());
		assertEquals(paqueteEntity.getImagenURL(), paquete.getImagenURL());
		assertEquals(paqueteEntity.getNombre(), paquete.getNombre());
	}
	
	/**
	 * Prueba para consultar un paquete que no existe de un evento.
	 *
	 * @throws throws EntityNotFoundException, IllegalOperationException
	 */
	@Test
	void testGetInvalidPaquete()  {
		assertThrows(EntityNotFoundException.class, ()->{
			eventoPaqueteService.getPaquete(evento.getId(), 0L);
		});
	}
	
	/**
	 * Prueba para consultar un paquete de un evento que no existe.
	 *
	 * @throws throws EntityNotFoundException, IllegalOperationException
	 */
	@Test
	void testGetPaqueteInvalidEvento() {
		assertThrows(EntityNotFoundException.class, ()->{
			PaqueteEntity paqueteEntity = paqueteList.get(0);
			eventoPaqueteService.getPaquete(0L, paqueteEntity.getId());
		});
	}
	
	/**
	 * Prueba para obtener un paquete no asociado a un evento.
	 *
	 */
	@Test
	void testGetNotAssociatedPaquete() {
		assertThrows(IllegalOperationException.class, ()->{
			EventoEntity newEvento = factory.manufacturePojo(EventoEntity.class);
			newEvento.setUsuario(usuario);
			entityManager.persist(newEvento);
			PaqueteEntity paquete = factory.manufacturePojo(PaqueteEntity.class);
			entityManager.persist(paquete);
			eventoPaqueteService.getPaquete(newEvento.getId(), paquete.getId());
		});
	}

	/**
	 * Prueba para actualizar los paquetes de un evento.
	 *
	 * @throws EntityNotFoundException
	 */
	@Test
	void testReplacePaquetes() throws EntityNotFoundException {
		List<PaqueteEntity> nuevaLista = new ArrayList<>();
		for (int i = 0; i < 3; i++) {
			PaqueteEntity paquete = factory.manufacturePojo(PaqueteEntity.class);
			entityManager.persist(paquete);
			evento.getPaquetes().add(paquete);
			nuevaLista.add(paquete);
		}
		eventoPaqueteService.replacePaquetes(evento.getId(), nuevaLista);
		
		List<PaqueteEntity> paqueteEntities = eventoPaqueteService.getPaquetes(evento.getId());
		for (PaqueteEntity aNuevaLista : nuevaLista) {
			assertTrue(paqueteEntities.contains(aNuevaLista));
		}
	}
	
	/**
	 * Prueba para actualizar los paquetes de un evento.
	 *
	 * @throws EntityNotFoundException
	 */
	@Test
	void testReplacePequetes2() throws EntityNotFoundException {
		List<PaqueteEntity> nuevaLista = new ArrayList<>();
		for (int i = 0; i < 3; i++) {
			PaqueteEntity entity = factory.manufacturePojo(PaqueteEntity.class);
			entityManager.persist(entity);
			nuevaLista.add(entity);
		}
		eventoPaqueteService.replacePaquetes(evento.getId(), nuevaLista);
		
		List<PaqueteEntity> authorEntities = eventoPaqueteService.getPaquetes(evento.getId());
		for (PaqueteEntity aNuevaLista : nuevaLista) {
			assertTrue(authorEntities.contains(aNuevaLista));
		}
	}
	
	
	/**
	 * Prueba para actualizar los paquetes de un evento que no existe.
	 *
	 * @throws EntityNotFoundException
	 */
	@Test
	void testReplacePaquetesInvalidEvento(){
		assertThrows(EntityNotFoundException.class, ()->{
			List<PaqueteEntity> nuevaLista = new ArrayList<>();
			for (int i = 0; i < 3; i++) {
				PaqueteEntity entity = factory.manufacturePojo(PaqueteEntity.class);
				entity.getEventos().add(evento);		
				entityManager.persist(entity);
				nuevaLista.add(entity);
			}
			eventoPaqueteService.replacePaquetes(0L, nuevaLista);
		});
	}
	
	/**
	 * Prueba para actualizar los paquetes que no existen de un evento.
	 *
	 * @throws EntityNotFoundException
	 */
	@Test
	void testReplaceInvalidPaquetes() {
		assertThrows(EntityNotFoundException.class, ()->{
			List<PaqueteEntity> nuevaLista = new ArrayList<>();
			PaqueteEntity entity = factory.manufacturePojo(PaqueteEntity.class);
			entity.setId(0L);
			nuevaLista.add(entity);
			eventoPaqueteService.replacePaquetes(evento.getId(), nuevaLista);
		});
	}
	
	/**
	 * Prueba para actualizar un paquete de un evento que no existe.
	 *
	 * @throws EntityNotFoundException
	 */
	@Test
	void testReplacePaquetesInvalidPaquete(){
		assertThrows(EntityNotFoundException.class, ()->{
			List<PaqueteEntity> nuevaLista = new ArrayList<>();
			for (int i = 0; i < 3; i++) {
				PaqueteEntity entity = factory.manufacturePojo(PaqueteEntity.class);
				entity.getEventos().add(evento);		
				entityManager.persist(entity);
				nuevaLista.add(entity);
			}
			eventoPaqueteService.replacePaquetes(0L, nuevaLista);
		});
	}

	/**
	 * Prueba desasociar un paquete con un evento.
	 *
	 */
	@Test
	void testRemovePaquete() throws EntityNotFoundException {
		for (PaqueteEntity paquete : paqueteList){
			eventoPaqueteService.removePaquete(evento.getId(), paquete.getId());
		}
		assertTrue(eventoPaqueteService.getPaquetes(evento.getId()).isEmpty());
	}
	
	/**
	 * Prueba desasociar un autor que no existe con un libro.
	 *
	 */
	@Test
	void testRemoveInvalidPaquete(){
		assertThrows(EntityNotFoundException.class, ()->{
			eventoPaqueteService.removePaquete(evento.getId(), 0L);
		});
	}
	
	/**
	 * Prueba desasociar un autor con un libro que no existe.
	 *
	 */
	@Test
	void testRemovePAqueteInvalidEvento(){
		assertThrows(EntityNotFoundException.class, ()->{
			eventoPaqueteService.removePaquete(0L, paqueteList.get(0).getId());
		});
	}

}
