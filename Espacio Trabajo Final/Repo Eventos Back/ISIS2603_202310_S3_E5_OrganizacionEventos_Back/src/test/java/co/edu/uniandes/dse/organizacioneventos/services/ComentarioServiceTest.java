package co.edu.uniandes.dse.organizacioneventos.services;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;

import javax.swing.text.html.parser.Entity;
import javax.transaction.Transactional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import co.edu.uniandes.dse.organizacioneventos.entities.ComentarioEntity;
import co.edu.uniandes.dse.organizacioneventos.entities.ProveedorEntity;
import co.edu.uniandes.dse.organizacioneventos.exceptions.EntityNotFoundException;
import co.edu.uniandes.dse.organizacioneventos.exceptions.IllegalOperationException;
import uk.co.jemos.podam.api.PodamFactory;
import uk.co.jemos.podam.api.PodamFactoryImpl;

@ExtendWith(SpringExtension.class)
@DataJpaTest
@Transactional
@Import(ComentarioService.class)
public class ComentarioServiceTest {
    @Autowired
    private ComentarioService comentarioService;

    @Autowired
    private TestEntityManager entityManager;

    private PodamFactory factory = new PodamFactoryImpl();

    private ProveedorEntity proveedorEntity;

    private List<ComentarioEntity> comentarioList = new ArrayList<>();
    
    @BeforeEach
    void setUp(){
        clearData();
        insertData();
    }

    private void clearData() {
        entityManager.getEntityManager().createQuery("delete from ComentarioEntity");
        entityManager.getEntityManager().createQuery("delete from ProveedorEntity");
    }

    private void insertData() {

		proveedorEntity = factory.manufacturePojo(ProveedorEntity.class);
		entityManager.persist(proveedorEntity);
		
		for (int i = 0; i < 3; i++) {
			ComentarioEntity entity = factory.manufacturePojo(ComentarioEntity.class);
			entity.setProveedor(proveedorEntity);
			entityManager.persist(entity);
			comentarioList.add(entity);
		}
		
		proveedorEntity.setComentarios(comentarioList);
	}

    @Test
    void testCreateComentario() throws EntityNotFoundException, IllegalOperationException{
        ComentarioEntity newEntity = factory.manufacturePojo(ComentarioEntity.class);
        ComentarioEntity result = comentarioService.createComentario(proveedorEntity.getId(), newEntity);
        assertNotNull(result);
        ComentarioEntity entity = entityManager.find(ComentarioEntity.class, result.getId());
        assertEquals(newEntity.getId(), entity.getId());
        assertEquals(newEntity.getCalificacion(), entity.getCalificacion());
    }
    /**
	 * Prueba para crear un comentario con un proveedor que no existe.
	 */
    @Test
    void testCreateComentarioInvalidProveedor() throws EntityNotFoundException{

        ComentarioEntity newEntity = factory.manufacturePojo(ComentarioEntity.class);
        assertThrows(EntityNotFoundException.class, ()->{
            comentarioService.createComentario(0L, newEntity);
        });
    }

    @Test
	void testGetComentarios() throws EntityNotFoundException {
		List<ComentarioEntity> list = comentarioService.getComentarios(proveedorEntity.getId());
		assertEquals(comentarioList.size(), list.size());
		for (ComentarioEntity entity : list) {
			boolean found = false;
			for (ComentarioEntity storedEntity : comentarioList) {
				if (entity.getId().equals(storedEntity.getId())) {
					found = true;
				}
			}
			assertTrue(found);
		}
	}

    @Test
	void testGetComentariosInvalidProveedor() {
		assertThrows(EntityNotFoundException.class, () -> {
			comentarioService.getComentarios(0L);
		});
	}
    @Test
	void testGetComentario() throws EntityNotFoundException {
		ComentarioEntity entity = comentarioList.get(0);
		ComentarioEntity resultEntity = comentarioService.getComentario(proveedorEntity.getId(), entity.getId());
		assertNotNull(resultEntity);
		assertEquals(entity.getId(), resultEntity.getId());
        assertEquals(entity.getProveedor(), resultEntity.getProveedor());
        assertEquals(entity.getDescripcion(), resultEntity.getDescripcion());
        assertEquals(entity.getCalificacion(), resultEntity.getCalificacion());
	}

    @Test
    void testGetComentarioInvalidProveedor(){
        assertThrows(EntityNotFoundException.class, ()->{
            ComentarioEntity entity = comentarioList.get(0);
            comentarioService.getComentario(0L, entity.getId());
        });
    }
    
    @Test
	void testGetInvalidComentario() {
		assertThrows(EntityNotFoundException.class, () -> {
			comentarioService.getComentario(proveedorEntity.getId(), 0L);
		});
	}

    @Test
	void testUpdateComentario() throws EntityNotFoundException {
		ComentarioEntity entity = comentarioList.get(0);
		ComentarioEntity pojoEntity = factory.manufacturePojo(ComentarioEntity.class);

		pojoEntity.setId(entity.getId());

		comentarioService.updateComentario(proveedorEntity.getId(), entity.getId(), pojoEntity);

		ComentarioEntity resp = entityManager.find(ComentarioEntity.class, entity.getId());

		assertEquals(pojoEntity.getId(), resp.getId());
        assertEquals(pojoEntity.getCalificacion(), resp.getCalificacion());
        assertEquals(pojoEntity.getNombreUsuario(), resp.getNombreUsuario());
        assertEquals(pojoEntity.getDescripcion(),resp.getDescripcion());
	}

    @Test
	void testUpdateComentarioInvalidProveedor() throws EntityNotFoundException {
		assertThrows(EntityNotFoundException.class, ()->{
			ComentarioEntity entity = comentarioList.get(0);
			ComentarioEntity pojoEntity = factory.manufacturePojo(ComentarioEntity.class);
			pojoEntity.setId(entity.getId());
			comentarioService.updateComentario(0L, entity.getId(), pojoEntity);
		});
		
	}

    @Test
    void testUpdateInvalidComentario(){
        assertThrows(EntityNotFoundException.class, ()->{
        ComentarioEntity pojoEntity = factory.manufacturePojo(ComentarioEntity.class);
        comentarioService.updateComentario(proveedorEntity.getId(), 0L, pojoEntity);
    });
    }

    @Test
    void testDeleteComentario() throws EntityNotFoundException {
        ComentarioEntity entity = comentarioList.get(0);
        comentarioService.deleteComentario(proveedorEntity.getId(), entity.getId());
        ComentarioEntity deleted = entityManager.find(ComentarioEntity.class, entity.getId());
        assertNull(deleted);
    }
    
    @Test
    void testDeleteReviewInvalidProveedor() {
        assertThrows (EntityNotFoundException.class, ()->{
            ComentarioEntity entity = comentarioList.get(0);
            comentarioService.deleteComentario(0L, entity.getId());
        });
    }
    
   
}
