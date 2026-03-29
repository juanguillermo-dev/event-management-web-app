package co.edu.uniandes.dse.organizacioneventos.services;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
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

@ExtendWith(SpringExtension.class)
@DataJpaTest
@Transactional
@Import(EventoService.class)

public class EventoServiceTest {

    @Autowired          
    private EventoService eventoService;
        
    @Autowired
    private TestEntityManager entityManager;
        
    private PodamFactory factory = new PodamFactoryImpl();
        
    private List <EventoEntity> eventoList = new ArrayList<>();
    private List <UsuarioEntity> usuariosList = new ArrayList<>();
        
    @BeforeEach
    void setUp(){
        clearData();
        insertData();
    }
        
    private void clearData() {
        entityManager.getEntityManager().createQuery("delete from EventoEntity");
        entityManager.getEntityManager().createQuery("delete from UsuarioEntity");    
    }
		    
    private void insertData(){

        for (int i=0; i<3; i++){
            UsuarioEntity usuarioEntity = factory.manufacturePojo(UsuarioEntity.class);
            entityManager.persist(usuarioEntity);
            usuariosList.add(usuarioEntity);
    
            EventoEntity eventoEntity = factory.manufacturePojo(EventoEntity.class);
            eventoEntity.setUsuario(usuariosList.get(i));
            entityManager.persist(eventoEntity);
            eventoList.add(eventoEntity);
        }

    }

    @Test
    void TestCreateEvento() throws IllegalOperationException, EntityNotFoundException{
                
        EventoEntity newEvento = factory.manufacturePojo(EventoEntity.class);
        newEvento.setUsuario(usuariosList.get(0));

        Calendar calendar = Calendar.getInstance();
		calendar.setTime(new Date()); 
		calendar.add(Calendar.DATE, 15);
		newEvento.setFecha(calendar.getTime());

        EventoEntity resultado = eventoService.createEvento(newEvento);
        assertNotNull(resultado);

        EventoEntity evento = entityManager.find(EventoEntity.class, resultado.getId());

        assertEquals(newEvento.getId(), evento.getId());
        assertEquals(newEvento.getNombre(), evento.getNombre());
        assertEquals(newEvento.getNumInvitados(), evento.getNumInvitados());
        assertEquals(newEvento.getGastoAproximado(), evento.getGastoAproximado());
        assertEquals(newEvento.getEstadoDeorganizacion(), evento.getEstadoDeorganizacion());
        assertEquals(newEvento.getImagenURL(), evento.getImagenURL());
        assertEquals(newEvento.getFecha(), evento.getFecha());
    }

    @Test
	void testCreateEventoInvalidDate() {
		assertThrows(IllegalOperationException.class, ()->{
			EventoEntity newEntity = factory.manufacturePojo(EventoEntity.class);
			Calendar calendar = Calendar.getInstance();
			calendar.setTime(new Date()); 
			calendar.add(Calendar.DATE, -15);
			newEntity.setFecha(calendar.getTime());
			eventoService.createEvento(newEntity);
		});
	}

    @Test
    void TestGetEvento() throws EntityNotFoundException{
        EventoEntity entity = eventoList.get(0);
        EventoEntity resultEntity = eventoService.getEvento(entity.getId());
        assertNotNull(resultEntity);

        assertEquals(entity.getId(), resultEntity.getId());
        assertEquals(entity.getNombre(), resultEntity.getNombre());
        assertEquals(entity.getNumInvitados(), resultEntity.getNumInvitados());
        assertEquals(entity.getGastoAproximado(), resultEntity.getGastoAproximado());
        assertEquals(entity.getEstadoDeorganizacion(), resultEntity.getEstadoDeorganizacion());
        assertEquals(entity.getImagenURL(), resultEntity.getImagenURL());
        assertEquals(entity.getFecha(), resultEntity.getFecha());
    }

    @Test
    void testGetInvalidEvento() {
        assertThrows(EntityNotFoundException.class,()->{
                eventoService.getEvento(0L);
        });
    }

    @Test
    void testUpdateEvento() throws EntityNotFoundException, IllegalOperationException {
        EventoEntity entity = eventoList.get(0);
        EventoEntity pojoEntity = factory.manufacturePojo(EventoEntity.class);
        pojoEntity.setId(entity.getId());
        eventoService.updateEvento(entity.getId(), pojoEntity);

        EventoEntity resp = entityManager.find(EventoEntity.class, entity.getId());
        
        assertEquals(pojoEntity.getId(), resp.getId());
        assertEquals(pojoEntity.getNombre(), resp.getNombre());
        assertEquals(pojoEntity.getNumInvitados(), resp.getNumInvitados());
        assertEquals(pojoEntity.getGastoAproximado(), resp.getGastoAproximado());
        assertEquals(pojoEntity.getEstadoDeorganizacion(), resp.getEstadoDeorganizacion());
        assertEquals(pojoEntity.getImagenURL(), resp.getImagenURL());
        assertEquals(pojoEntity.getFecha(), resp.getFecha());
    }

    @Test
    void testUpdateEventoInvalid() {
        assertThrows(EntityNotFoundException.class, () -> {
                EventoEntity pojoEntity = factory.manufacturePojo(EventoEntity.class);
                pojoEntity.setId(0L);
                eventoService.updateEvento(0L, pojoEntity);
        });
    }
    
    @Test
    void testDeleteEvento() throws EntityNotFoundException, IllegalOperationException {
        EventoEntity entity = eventoList.get(1);
        eventoService.deleteEvento(entity.getId());
        EventoEntity deleted = entityManager.find(EventoEntity.class, entity.getId());
        assertNull(deleted);
    }

    @Test
    void testDeleteInvalidEvento() {
        assertThrows(EntityNotFoundException.class, ()->{
            eventoService.deleteEvento(0L);
        });
    }
}

