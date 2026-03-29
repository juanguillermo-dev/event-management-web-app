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
import co.edu.uniandes.dse.organizacioneventos.entities.UbicacionEntity;
import co.edu.uniandes.dse.organizacioneventos.exceptions.EntityNotFoundException;
import uk.co.jemos.podam.api.PodamFactory;
import uk.co.jemos.podam.api.PodamFactoryImpl;

@ExtendWith(SpringExtension.class)
@DataJpaTest
@Transactional
@Import({ EventoService.class, EventoUbicacionService.class })

public class EventoUbicacionServiceTest {
    
    @Autowired
	private TestEntityManager entityManager;

	@Autowired
	private EventoUbicacionService eventoUbicacionService;

	@Autowired
	private EventoService eventoService;

	private PodamFactory factory = new PodamFactoryImpl();

	private List<UbicacionEntity> ubicacionesList = new ArrayList<>();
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
		entityManager.getEntityManager().createQuery("delete from UbicacionEntity").executeUpdate();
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
			UbicacionEntity ubicacion = factory.manufacturePojo(UbicacionEntity.class);
			entityManager.persist(ubicacion);
			ubicacionesList.add(ubicacion);
			if (i == 0) {
				eventosList.get(i).setUbicacion(ubicacion);
			}
		}
	}



	/**
	 * Prueba para remplazar las instancias de Eventos asociadas a una instancia de
	 * Ubicacion.
	 * 
	 * @throws EntityNotFoundException
	 */
	@Test
	void testReplaceUbicacion() throws EntityNotFoundException {
		EventoEntity entity = eventosList.get(0);
		eventoUbicacionService.replaceUbicacion(entity.getId(), ubicacionesList.get(1).getId());
		entity = eventoService.getEvento(entity.getId());
		assertEquals(entity.getUbicacion(), ubicacionesList.get(1));
	}
	
	/**
	 * Prueba para remplazar las instancias de Eventos asociadas a una instancia de
	 * Ubicacion con un evento que no existe
	 * 
	 * @throws EntityNotFoundException
	 */
	@Test
	void testReplaceUbicacionInvalidEvento() {
		assertThrows(EntityNotFoundException.class, ()->{
			eventoUbicacionService.replaceUbicacion(0L, ubicacionesList.get(1).getId());
		});
	}
	
	/**
	 * Prueba para remplazar las instancias de Eventos asociadas a una instancia de
	 * Ubicacion que no existe.
	 * 
	 * @throws EntityNotFoundException
	 */
	@Test
	void testReplaceInvalidUbicacion() {
		assertThrows(EntityNotFoundException.class, ()->{
			EventoEntity entity = eventosList.get(0);
			eventoUbicacionService.replaceUbicacion(entity.getId(), 0L);
		});
	}

	/**
	 * Prueba para desasociar un evento existente de una Ubicacion existente
	 * 
	 * @throws EntityNotFoundException
	 *
	 * @throws co.edu.uniandes.csw.bookstore.exceptions.BusinessLogicException
	 */
	@Test
	void testRemoveUbicacion() throws EntityNotFoundException {
		eventoUbicacionService.removeUbicacion(eventosList.get(0).getId());
		EventoEntity response = eventoService.getEvento(eventosList.get(0).getId());
		assertNull(response.getUbicacion());
	}
	
	/**
	 * Prueba para desasociar un evento que no existe de una Ubicacion
	 * 
	 * @throws EntityNotFoundException
	 *
	 * @throws co.edu.uniandes.csw.bookstore.exceptions.BusinessLogicException
	 */
	@Test
	void testRemoveUbicacionInvalidEvento() throws EntityNotFoundException {
		assertThrows(EntityNotFoundException.class, ()->{
			eventoUbicacionService.removeUbicacion(0L);
		});
	}
	

}
