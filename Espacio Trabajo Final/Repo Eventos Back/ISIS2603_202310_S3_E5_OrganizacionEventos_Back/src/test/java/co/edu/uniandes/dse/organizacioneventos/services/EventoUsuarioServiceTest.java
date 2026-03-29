package co.edu.uniandes.dse.organizacioneventos.services;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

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
import uk.co.jemos.podam.api.PodamFactory;
import uk.co.jemos.podam.api.PodamFactoryImpl;

@ExtendWith(SpringExtension.class)
@DataJpaTest
@Transactional
@Import({ EventoService.class, EventoUsuarioService.class })

public class EventoUsuarioServiceTest {
    
    @Autowired
	private TestEntityManager entityManager;

	@Autowired
	private EventoUsuarioService eventoUsuarioService;

	@Autowired
	private EventoService eventoService;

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
			UsuarioEntity usuario = factory.manufacturePojo(UsuarioEntity.class);
			entityManager.persist(usuario);
			usuariosList.add(usuario);
			if (i == 0) {
				eventosList.get(i).setUsuario(usuario);
			}
		}
	}



	/**
	 * Prueba para remplazar las instancias de Books asociadas a una instancia de
	 * Editorial.
	 * 
	 * @throws EntityNotFoundException
	 */
	@Test
	void testReplaceUsuario() throws EntityNotFoundException {
		EventoEntity entity = eventosList.get(0);
		eventoUsuarioService.replaceUsuario(entity.getId(), usuariosList.get(1).getId());
		entity = eventoService.getEvento(entity.getId());
		assertEquals(entity.getUsuario(), usuariosList.get(1));
	}
	
	/**
	 * Prueba para remplazar las instancias de Books asociadas a una instancia de
	 * Editorial con un libro que no existe
	 * 
	 * @throws EntityNotFoundException
	 */
	@Test
	void testReplaceUsaurioInvalidEvento() {
		assertThrows(EntityNotFoundException.class, ()->{
			eventoUsuarioService.replaceUsuario(0L, usuariosList.get(1).getId());
		});
	}
	
	/**
	 * Prueba para remplazar las instancias de Books asociadas a una instancia de
	 * Editorial que no existe.
	 * 
	 * @throws EntityNotFoundException
	 */
	@Test
	void testReplaceInvalidUsuario() {
		assertThrows(EntityNotFoundException.class, ()->{
			EventoEntity entity = eventosList.get(0);
			eventoUsuarioService.replaceUsuario(entity.getId(), 0L);
		});
	}

	/**
	 * Prueba para desasociar un Book existente de un Editorial existente
	 * 
	 * @throws EntityNotFoundException
	 *
	 * @throws co.edu.uniandes.csw.bookstore.exceptions.BusinessLogicException
	 */
	@Test
	void testRemoveUsuario() throws EntityNotFoundException {
		eventoUsuarioService.removeUsuario(eventosList.get(0).getId());
		EventoEntity response = eventoService.getEvento(eventosList.get(0).getId());
		assertNull(response.getUsuario());
	}
	
	/**
	 * Prueba para desasociar un Book que no existe de un Editorial
	 * 
	 * @throws EntityNotFoundException
	 *
	 * @throws co.edu.uniandes.csw.bookstore.exceptions.BusinessLogicException
	 */
	@Test
	void testRemoveUsuarioInvalidEvento() throws EntityNotFoundException {
		assertThrows(EntityNotFoundException.class, ()->{
			eventoUsuarioService.removeUsuario(0L);
		});
	}
	

}
	
	
