package co.edu.uniandes.dse.organizacioneventos.services;

import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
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
import co.edu.uniandes.dse.organizacioneventos.exceptions.IllegalOperationException;
import uk.co.jemos.podam.api.PodamFactory;
import uk.co.jemos.podam.api.PodamFactoryImpl;


@ExtendWith(SpringExtension.class)
@DataJpaTest
@Transactional
@Import({ UbicacionService.class, UbicacionEventoService.class })

public class UbicacionEventoServiceTest {

        @Autowired
        private TestEntityManager entityManager;

        @Autowired
        private UbicacionEventoService ubicacionEventoService;

        @Autowired
        private UbicacionService ubicacionService;

        private PodamFactory factory = new PodamFactoryImpl();

        private UbicacionEntity ubicacion = new UbicacionEntity();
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
            entityManager.clear();
            entityManager.getEntityManager().createQuery("delete from UbicacionEntity").executeUpdate();
            entityManager.getEntityManager().createQuery("delete from EventoEntity").executeUpdate();
        }

        /**
        * Inserta los datos iniciales para el correcto funcionamiento de las pruebas.
        */
        private void insertData() {
            for (int i = 0; i < 3; i++) {
                UbicacionEntity ubicaciones = factory.manufacturePojo(UbicacionEntity.class);
                entityManager.persist(ubicaciones);
            }
            for (int i = 0; i < 3; i++) {
                EventoEntity eventos = factory.manufacturePojo(EventoEntity.class);
                entityManager.persist(eventos);
                eventosList.add(eventos);
            }
        }

        /**
        * Prueba para asociar un Ubicacion existente a un Evento.
        */

        @Test
        void testAddEvento() throws EntityNotFoundException, IllegalOperationException{
            UbicacionEntity newUbicacion = factory.manufacturePojo(UbicacionEntity.class);
            newUbicacion.setEvento(eventosList);
            entityManager.persist(newUbicacion);
            EventoEntity evento = factory.manufacturePojo(EventoEntity.class);
            entityManager.persist(evento);
            ubicacionEventoService.addEvento(evento.getId(),newUbicacion.getId());
            EventoEntity lastEvento = ubicacionEventoService.getEvento(newUbicacion.getId(), evento.getId());
            assertEquals(evento.getId(), lastEvento.getId());
            assertEquals(evento.getFecha(), lastEvento.getFecha());
            assertEquals(evento.getNombre(), lastEvento.getNombre());
        }

        @Test
        void testAddInvalidEvento(){
            assertThrows (EntityNotFoundException.class, () -> {
                UbicacionEntity newUbicacion = factory.manufacturePojo(UbicacionEntity.class);
                newUbicacion.setEvento(eventosList);
                entityManager.persist(newUbicacion);
                ubicacionEventoService.addEvento(newUbicacion.getId(), 0L);

            });
        }

        @Test
        void testAddEventoInvalidUbicacion(){
            assertThrows (EntityNotFoundException.class, () -> {
                EventoEntity evento = factory.manufacturePojo(EventoEntity.class);
                entityManager.persist(evento);
                ubicacionEventoService.addEvento(0L, evento.getId());
            });
        }

        @Test
        void testGetEventos() throws EntityNotFoundException {
            List<EventoEntity> List = ubicacionEventoService.getEventos(eventosList.get(0).getId());
            assertEquals(0, List.size());
        }

        @Test
        void testGeTEventosInvalidUbicacion() {
            assertThrows(EntityNotFoundException.class,()->{
                ubicacionEventoService.getEventos(0L);
            });
        }

        @Test
        void testGetEventoInvalidUbicacion(){
            assertThrows(EntityNotFoundException.class,()->{
                ubicacionEventoService.getEvento(0L, eventosList.get(0).getId());
            });
        }

        @Test
        void testGetInvalidEvento(){
            assertThrows(EntityNotFoundException.class,()->{
                ubicacionEventoService.getEvento(eventosList.get(0).getId(), 0L);
            });
        }

        @Test
        void testReplaceEventos() throws EntityNotFoundException {
            UbicacionEntity entity = ubicacionService.getUbicacion(eventosList.get(0).getId());
            List<EventoEntity> list = eventosList.subList(1, 3);
            ubicacionEventoService.replaceEventos(entity.getId(), list);

            for (EventoEntity evento : list) {
                EventoEntity e = entityManager.find(EventoEntity.class, evento.getId());
                assertEquals(evento.getId(), e.getId());
            }
        }

        @Test
        void testReplaceInvalidEventos(){
            assertThrows (EntityNotFoundException.class, () -> {
                List<EventoEntity> list = eventosList.subList(1, 3);
                ubicacionEventoService.replaceEventos(0L, list);
            });
        }

        @Test
        void testReplaceEventosInvalidUbicacion(){
            assertThrows (EntityNotFoundException.class, () -> {
                List<EventoEntity> list = eventosList.subList(1, 3);
                ubicacionEventoService.replaceEventos(0L, list);
            });
        }

}