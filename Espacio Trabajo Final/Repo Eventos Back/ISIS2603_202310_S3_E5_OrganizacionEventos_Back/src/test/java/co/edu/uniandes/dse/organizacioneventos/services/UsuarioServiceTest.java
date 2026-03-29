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

import co.edu.uniandes.dse.organizacioneventos.entities.UsuarioEntity;
import co.edu.uniandes.dse.organizacioneventos.entities.EventoEntity;
import co.edu.uniandes.dse.organizacioneventos.exceptions.EntityNotFoundException;
import co.edu.uniandes.dse.organizacioneventos.exceptions.IllegalOperationException;
import uk.co.jemos.podam.api.PodamFactory;
import uk.co.jemos.podam.api.PodamFactoryImpl;

@ExtendWith(SpringExtension.class)
@DataJpaTest
@Transactional
@Import(UsuarioService.class)

public class UsuarioServiceTest {

    @Autowired          
    private UsuarioService usuarioService;
        
    @Autowired
    private TestEntityManager entityManager;
        
    private PodamFactory factory = new PodamFactoryImpl();

    private List <UsuarioEntity> usuariosList = new ArrayList<>();
    private List <EventoEntity> eventosList = new ArrayList<>();

    
    @BeforeEach
    void setUp(){
        clearData();
        insertData();
    }
        
    private void clearData() {
        entityManager.getEntityManager().createQuery("delete from UsuarioEntity");    
        entityManager.getEntityManager().createQuery("delete from EventoEntity");
    }
        
    private void insertData(){

        for (int i=0; i<3; i++){
            UsuarioEntity usuarioEntity = factory.manufacturePojo(UsuarioEntity.class);
            entityManager.persist(usuarioEntity);
            usuariosList.add(usuarioEntity);
        }
        
        for (int i=0; i<3; i++){
            EventoEntity eventoEntity = factory.manufacturePojo(EventoEntity.class);
            eventoEntity.setUsuario(usuariosList.get(i));
            entityManager.persist(eventoEntity);
            eventosList.add(eventoEntity);
        }
        
    }



    @Test
    void TestCreateUsuario() throws IllegalOperationException{
                
        UsuarioEntity newUsuario = factory.manufacturePojo(UsuarioEntity.class);
        newUsuario.setEventos(eventosList);

        UsuarioEntity resultado = usuarioService.createUsuario(newUsuario);

        assertNotNull(resultado);

        UsuarioEntity usuario = entityManager.find(UsuarioEntity.class, resultado.getId());

        assertEquals(newUsuario.getId(), usuario.getId());
        assertEquals(newUsuario.getNombre(), usuario.getNombre());
        assertEquals(newUsuario.getCorreo(), usuario.getCorreo());
    
    }






    @Test
    void testCreateUsuarioEventosNull(){
        assertThrows(IllegalOperationException.class, () ->{
            UsuarioEntity newUsuario = factory.manufacturePojo(UsuarioEntity.class);
            newUsuario.setEventos(null);
            usuarioService.createUsuario(newUsuario);
        });
    }





    @Test
    void TestGetUsuario() throws EntityNotFoundException{

        UsuarioEntity entity = usuariosList.get(0);
        UsuarioEntity resultEntity = usuarioService.getUsuario(entity.getId());
        assertNotNull(resultEntity);

        assertEquals(entity.getId(), resultEntity.getId());
        assertEquals(entity.getNombre(), resultEntity.getNombre());
        assertEquals(entity.getCorreo(), resultEntity.getCorreo());
       
    }


    @Test
    void testGetInvalidUsuario() {
        assertThrows(EntityNotFoundException.class,()->{
                usuarioService.getUsuario(0L);
        });
    }


    @Test
    void testUpdateUsuario() throws EntityNotFoundException, IllegalOperationException {
        UsuarioEntity entity = usuariosList.get(0);
        UsuarioEntity pojoEntity = factory.manufacturePojo(UsuarioEntity.class);
        pojoEntity.setId(entity.getId());
        usuarioService.updateUsuario(entity.getId(), pojoEntity);

        UsuarioEntity resp = entityManager.find(UsuarioEntity.class, entity.getId());
        
        assertEquals(pojoEntity.getId(), resp.getId());
        assertEquals(pojoEntity.getNombre(), resp.getNombre());
        assertEquals(pojoEntity.getCorreo(), resp.getCorreo());
     
    }


    @Test
    void testUpdateUsuarioInvalid() {
        assertThrows(EntityNotFoundException.class, () -> {
                UsuarioEntity pojoEntity = factory.manufacturePojo(UsuarioEntity.class);
                pojoEntity.setId(0L);
                usuarioService.updateUsuario(0L, pojoEntity);
        });
    }
    
    @Test
    void testDeleteUsuario() throws EntityNotFoundException, IllegalOperationException {
        UsuarioEntity entity = usuariosList.get(1);
        usuarioService.deleteUsuario(entity.getId());
        UsuarioEntity deleted = entityManager.find(UsuarioEntity.class, entity.getId());
        assertNull(deleted);
    }

    @Test
    void testDeleteInvalidUsuario() {
        assertThrows(EntityNotFoundException.class, ()->{
            usuarioService.deleteUsuario(0L);
        });
    }
}



